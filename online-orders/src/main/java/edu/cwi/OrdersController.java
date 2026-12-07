package edu.cwi;

import io.javalin.apibuilder.CrudHandler;
import io.javalin.http.Context;
import edu.cwi.data.User;
import edu.cwi.data.UserMapper;
import edu.cwi.data.Order;
import edu.cwi.data.OrderMapper;
import edu.cwi.data.OrderItem;
import edu.cwi.data.OrderItemMapper;
import edu.cwi.data.MyBatisConfiguration;
import java.math.BigDecimal;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.apache.ibatis.session.SqlSession;


public class OrdersController implements CrudHandler {

    @Override
    public void getAll(Context ctx) {

        int userId = ctx.cookieStore().get("user-id");

        try (SqlSession session = MyBatisConfiguration.getSqlSessionFactory().openSession()) {
            UserMapper userMapper = session.getMapper(UserMapper.class);

            OrderMapper orderMapper = session.getMapper(OrderMapper.class);

            User user = userMapper.getById(userId);

            if (user == null) {
                ctx.cookieStore().clear();
                ctx.redirect("/login.html");
                return;
            }

            List<Order> orders = orderMapper.getUserOrders(userId);

            Map<String, Object> model = new HashMap<>();

            model.put("user", user);
            model.put("orders", orders);

            ctx.render("orders.jte", model);
        }
    }

    @Override
    public void getOne(Context ctx, String resourceId) {

        try (SqlSession session =
                MyBatisConfiguration.getSqlSessionFactory().openSession()) {

            OrderMapper orderMapper =
                session.getMapper(OrderMapper.class);

            Order order =
                orderMapper.getOrder(Integer.parseInt(resourceId));

            if (order != null) {
                ctx.json(order);
            } else {
                ctx.status(404).result("Order not found");
            }
        }
    }

    
    
    @Override
    public void create(Context ctx) {

        // Get the logged-in user's ID
        Integer userId = ctx.cookieStore().get("user-id");

        if (userId == null) {
            ctx.redirect("/login.html");
            return;
        }

        // Get the order amount from the submitted form
        String amount = ctx.formParam("amount");

        if (amount == null || amount.isBlank()) {
            ctx.status(400).result("Please enter an order amount.");
            return;
        }

        try {
            BigDecimal totalAmount = new BigDecimal(amount);

            if (totalAmount.compareTo(BigDecimal.ZERO) <= 0) {
                ctx.status(400).result("Order amount must be greater than zero.");
                return;
            }

            try (SqlSession session =
                    MyBatisConfiguration.getSqlSessionFactory().openSession()) {

                UserMapper userMapper =
                    session.getMapper(UserMapper.class);

                OrderMapper orderMapper =
                    session.getMapper(OrderMapper.class);

                User user = userMapper.getById(userId);

                if (user == null) {
                    ctx.cookieStore().clear();
                    ctx.redirect("/login.html");
                    return;
                }

                // Create the order
                Order order = new Order();
                order.setUserId(userId);
                order.setTotalAmount(totalAmount);

                // Insert into database
                orderMapper.insert(order);

                session.commit();
            }

            ctx.redirect("/orders");

        } catch (NumberFormatException e) {
            ctx.status(400).result("Please enter a valid order amount.");
        }
    }



    @Override
    public void update(Context ctx, String resourceId) {
        ctx.status(405).result("Updating transactions is not supported.");
    }

    @Override
    public void delete(Context ctx, String resourceId) {
        ctx.status(405).result("Deleting transactions is not supported.");
    }
}
