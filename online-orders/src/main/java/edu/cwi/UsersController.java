package edu.cwi;

import edu.cwi.data.User;
import edu.cwi.data.UserMapper;
import edu.cwi.data.MyBatisConfiguration;

import io.javalin.http.Context;

import org.apache.ibatis.session.SqlSession;

import org.mindrot.jbcrypt.BCrypt;


public class UsersController {
    
    public static void create(Context ctx) {

        try (SqlSession session =
                MyBatisConfiguration.getSqlSessionFactory().openSession()) {

            UserMapper mapper = session.getMapper(UserMapper.class);

            // Convert the incoming JSON into a User object
            User user = ctx.bodyAsClass(User.class);

            // Hash the submitted password
            String hashedPassword =
                BCrypt.hashpw(user.getPassword(), BCrypt.gensalt());

            user.setPassword(hashedPassword);

            // Set the default role
            user.setRole("CUSTOMER");

            // Insert the user into the database
            mapper.insert(user);

            // Save the database changes
            session.commit();

            // Store the user ID and role in cookies
            ctx.cookieStore().set("user-id", user.getId());
            ctx.cookieStore().set("user-role", user.getRole());

            // Redirect to the orders page
            ctx.redirect("/orders");
        }
    }


    public User authenticateUser(Context ctx, String username, String password) {

        try (SqlSession session =
                MyBatisConfiguration.getSqlSessionFactory().openSession()) {

            UserMapper mapper = session.getMapper(UserMapper.class);

            User user = mapper.getByUsername(username);

            if (user != null) {

                if (BCrypt.checkpw(password, user.getPassword())) {
                    return user;
                }
            }

            return null;
        }
    }
}
