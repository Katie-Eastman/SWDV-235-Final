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

            config.routes.apiBuilder(() -> {

                OrdersController ordersController = new OrdersController();

                // Default page
                get("/", ctx -> ctx.redirect("/login.html"));

                // Public registration and login routes
                post("/register", UsersController::create);

                post("/login", AuthController::authenticate);

                post("/logout", AuthController::logout);

                // Protected order routes
                get("/orders", ordersController::getAll,
                    AppRole.CUSTOMER, AppRole.ADMIN);

            });

        }).start(7070);
    }

}
