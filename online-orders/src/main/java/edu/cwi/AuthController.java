package edu.cwi;

import edu.cwi.data.User;
import io.javalin.http.Context;


public class AuthController {

    public static void authenticate(Context ctx) {

        UsersController usersController = new UsersController();

        String username = ctx.formParam("username");
        String password = ctx.formParam("password");

        User user = usersController.authenticateUser(
            ctx, username, password
        );

        if (user != null) {

            ctx.cookieStore().set("user-id", user.getId());
            ctx.cookieStore().set("user-role", user.getRole());

            ctx.redirect("/orders");

        } else {

            ctx.cookieStore().clear();

            throw new io.javalin.http.UnauthorizedResponse();
        }
    }

    // Log out user
    public static void logout(Context ctx) {

        ctx.cookieStore().clear();

        ctx.redirect("/");
    }

}
