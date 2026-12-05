package edu.cwi;

import static io.javalin.apibuilder.ApiBuilder.*;

import io.javalin.Javalin;
import io.javalin.http.UnauthorizedResponse;
import io.javalin.rendering.template.JavalinJte;

public class Main {

    public static void main(String[] args) {

        var app = Javalin.create(config -> {

            // Configure JTE
            config.fileRenderer(new JavalinJte());

            //Configure static HTML files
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

                // Default page
                get("/", ctx -> ctx.redirect("/login.html"));

                // Public registration and login routes
                post("/register", UsersController::create);

                post("/login", AuthController::authenticate);

                post("/logout", AuthController::logout);

            });

        }).start(7070);
    }
}
