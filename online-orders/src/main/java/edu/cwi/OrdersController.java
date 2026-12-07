package edu.cwi;

import io.javalin.apibuilder.CrudHandler;
import io.javalin.http.Context;

import edu.cwi.data.*;

import org.apache.ibatis.session.SqlSession;

import java.math.BigDecimal;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class OrdersController implements CrudHandler {

    // LIST ALL ORDERS
    @Override
    public void getAll(Context ctx) {

        Integer userId = ctx.cookieStore().get("user-id");

        if (userId == null) {
            ctx.redirect("/login.html");
            return;
        }

        try (SqlSession session =
                MyBatisConfiguration.getSqlSessionFactory().openSession()) {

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


    // VIEW ONE ORDER AND ITS ITEMS
    @Override
    public void getOne(Context ctx, String resourceId) {

        Integer userId = ctx.cookieStore().get("user-id");

        if (userId == null) {
            ctx.redirect("/login.html");
            return;
        }

        try (SqlSession session =
                MyBatisConfiguration.getSqlSessionFactory().openSession()) {

            UserMapper userMapper = session.getMapper(UserMapper.class);
            OrderMapper orderMapper = session.getMapper(OrderMapper.class);
            OrderItemMapper itemMapper =
                session.getMapper(OrderItemMapper.class);

            User user = userMapper.getById(userId);

            Order order = orderMapper.getOrder(
                Integer.parseInt(resourceId)
            );

            if (user == null || order == null ||
                    order.getUserId() != userId) {

                ctx.status(404).result("Order not found.");
                return;
            }

            List<OrderItem> items =
                itemMapper.getOrderItems(order.getId());

            Map<String, Object> model = new HashMap<>();

            model.put("user", user);
            model.put("order", order);
            model.put("items", items);

            ctx.render("order.jte", model);
        }
    }


    // CREATE AN ORDER
    @Override
    public void create(Context ctx) {

        Integer userId = ctx.cookieStore().get("user-id");

        if (userId == null) {
            ctx.redirect("/login.html");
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

            // Create a new empty order
            Order order = new Order();

            order.setUserId(userId);
            order.setTotalAmount(BigDecimal.ZERO);

            // Insert the order into the database
            orderMapper.insert(order);

            session.commit();

            // Redirect to the new order's details page
            ctx.redirect("/orders/" + order.getId());
        }
    }




    // CREATE AN ORDER ITEM
    public void createOrderItem(Context ctx) {

        Integer userId = ctx.cookieStore().get("user-id");

        if (userId == null) {
            ctx.redirect("/login.html");
            return;
        }

        int orderId = Integer.parseInt(ctx.pathParam("id"));

        try (SqlSession session =
                MyBatisConfiguration.getSqlSessionFactory().openSession()) {

            UserMapper userMapper = session.getMapper(UserMapper.class);
            OrderMapper orderMapper = session.getMapper(OrderMapper.class);
            OrderItemMapper itemMapper =
                session.getMapper(OrderItemMapper.class);

            User user = userMapper.getById(userId);
            Order order = orderMapper.getOrder(orderId);

            // Make sure the order belongs to the logged-in user
            if (user == null || order == null ||
                    order.getUserId() != userId) {

                ctx.status(404).result("Order not found.");
                return;
            }

            String itemName = ctx.formParam("itemName");
            String description = ctx.formParam("itemDescription");
            String priceString = ctx.formParam("itemPrice");
            String quantityString = ctx.formParam("quantity");

            if (itemName == null || itemName.isBlank() ||
                    priceString == null || quantityString == null) {

                ctx.status(400).result("Please complete all required fields.");
                return;
            }

            BigDecimal price = new BigDecimal(priceString);
            int quantity = Integer.parseInt(quantityString);

            if (price.compareTo(BigDecimal.ZERO) <= 0 || quantity <= 0) {
                ctx.status(400).result("Price and quantity must be positive.");
                return;
            }

            BigDecimal total = price.multiply(
                BigDecimal.valueOf(quantity)
            );

            OrderItem item = new OrderItem();

            item.setOrderId(orderId);
            item.setItemName(itemName);
            item.setItemDescription(description);
            item.setItemPrice(price);
            item.setQuantity(quantity);
            item.setTotal(total);

            itemMapper.insert(item);

            // Update the order's total
            orderMapper.addToTotal(orderId, total);

            session.commit();

            ctx.redirect("/orders/" + orderId);

        } catch (NumberFormatException e) {
            ctx.status(400).result("Invalid price or quantity.");
        }
    }


    // DELETE AN ORDER ITEM
    public void deleteOrderItem(Context ctx) {

        Integer userId = ctx.cookieStore().get("user-id");

        if (userId == null) {
            ctx.redirect("/login.html");
            return;
        }

        int itemId = Integer.parseInt(ctx.pathParam("id"));

        try (SqlSession session =
                MyBatisConfiguration.getSqlSessionFactory().openSession()) {

            UserMapper userMapper = session.getMapper(UserMapper.class);
            OrderMapper orderMapper = session.getMapper(OrderMapper.class);
            OrderItemMapper itemMapper =
                session.getMapper(OrderItemMapper.class);

            User user = userMapper.getById(userId);
            OrderItem item = itemMapper.getById(itemId);

            if (user == null || item == null) {
                ctx.status(404).result("Item not found.");
                return;
            }

            // Find the order associated with this item
            Order order = orderMapper.getOrder(item.getOrderId());

            if (order == null || order.getUserId() != userId) {
                ctx.status(404).result("Item not found.");
                return;
            }

            int orderId = order.getId();

            // Delete the item
            itemMapper.delete(itemId);

            // Update the order total
            orderMapper.subtractFromTotal(orderId, item.getTotal());

            session.commit();

            // Return to the order details page
            ctx.redirect("/orders/" + orderId);
        }
    }


    // UPDATING AN ENTIRE ORDER IS NOT SUPPORTED
    @Override
    public void update(Context ctx, String resourceId) {
        ctx.status(405).result("Updating orders is not supported.");
    }


    // DELETING AN ENTIRE ORDER IS NOT SUPPORTED
    @Override
    public void delete(Context ctx, String resourceId) {
        ctx.status(405).result("Deleting orders is not supported.");
    }
}
