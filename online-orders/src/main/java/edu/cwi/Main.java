package edu.cwi;

import static io.javalin.apibuilder.ApiBuilder.*;

import io.javalin.Javalin; 
import io.javalin.http.UnauthorizedResponse; 
import io.javalin.rendering.template.JavalinJte;

import gg.jte.ContentType; 
import gg.jte.TemplateEngine; 
import gg.jte.resolve.DirectoryCodeResolver;

import java.io.File;

public class Main {

    public static void main(String[] args) {

        var app = Javalin.create(config -> {

            // Configure JTE
            config.fileRenderer(new JavalinJte(
                TemplateEngine.create(
                    new DirectoryCodeResolver(
                        new File("online-orders/src/main/resources/templates").toPath()
                    ),
                    ContentType.Html
                )
            ));

            // Configure static HTML files
            config.staticFiles.add("/public");

            // Check user roles before accessing protected routes
            config.routes.beforeMatched(ctx -> {

                if (ctx.routeRoles().isEmpty()) {
                    return;
                }

                String role = ctx.cookieStore().get("user-role");

                if (role == null) {
                    throw new UnauthorizedResponse();
                }

                AppRole appRole;

                try {
                    appRole = AppRole.valueOf(role);
                }
                catch (IllegalArgumentException e) {
                    throw new UnauthorizedResponse();
                }

                if (!ctx.routeRoles().contains(appRole)) {
                    throw new UnauthorizedResponse();
                }
            });

            config.routes.exception(
                io.javalin.http.UnauthorizedResponse.class,
                (e, ctx) -> ctx.redirect("/unauthorized.html")
            );

            
            config.routes.apiBuilder(() -> {

                OrdersController ordersController = new OrdersController();

                // Default page
                get("/", ctx -> ctx.redirect("/login.html"));

                // Registration and login
                post("/register", UsersController::create);
                post("/login", AuthController::authenticate);
                post("/logout", AuthController::logout);

                // List all orders
                get("/orders", ordersController::getAll,
                    AppRole.CUSTOMER, AppRole.ADMIN);

                // Create an order
                post("/orders", ordersController::create,
                    AppRole.CUSTOMER, AppRole.ADMIN);

                // View an individual order
                get("/orders/{id}", ctx ->
                    ordersController.getOne(ctx, ctx.pathParam("id")),
                    AppRole.CUSTOMER, AppRole.ADMIN);

                // Add an item to an order
                post("/orders/{id}/items", ordersController::createOrderItem,
                    AppRole.CUSTOMER, AppRole.ADMIN);

                // Delete an order item
                delete("/orders/items/{id}", ordersController::deleteOrderItem,
                    AppRole.CUSTOMER, AppRole.ADMIN);

            });


        }).start(7070);
    }

}
