package gg.jte.generated.ondemand;
@SuppressWarnings("unchecked")
public final class JteordersGenerated {
	public static final String JTE_NAME = "orders.jte";
	public static final int[] JTE_LINE_INFO = {0,0,0,0,0,10,10,10,10,18,18,22,22,24,24,28,28,28,32,32,32,36,36,36,39,39,39,39,47,47,49,49,72,72,72,0,1,1,1,1};
	public static void render(gg.jte.html.HtmlTemplateOutput jteOutput, gg.jte.html.HtmlInterceptor jteHtmlInterceptor, edu.cwi.data.User user, java.util.List<edu.cwi.data.Order> orders) {
		jteOutput.writeContent("\n<!DOCTYPE html>\n<html>\n<head>\n    <title>My Orders</title>\n</head>\n<body>\n\n    <h1>Welcome, ");
		jteOutput.setContext("h1", null);
		jteOutput.writeUserContent(user.getFirstName());
		jteOutput.writeContent("!</h1>\n\n    <h2>My Orders</h2>\n\n    <p>Here are your current orders.</p>\n\n    <hr>\n\n    ");
		if (orders.isEmpty()) {
			jteOutput.writeContent("\n\n        <p>You haven't placed any orders yet.</p>\n\n    ");
		} else {
			jteOutput.writeContent("\n\n        ");
			for (var order : orders) {
				jteOutput.writeContent("\n\n            <div>\n\n                <h3>Order #");
				jteOutput.setContext("h3", null);
				jteOutput.writeUserContent(order.getId());
				jteOutput.writeContent("</h3>\n\n                <p>\n                    Date:\n                    ");
				jteOutput.setContext("p", null);
				jteOutput.writeUserContent(order.getOrderDate() == null ? "Not available" : order.getOrderDate().toString());
				jteOutput.writeContent("\n                </p>\n\n                <p>\n                    Total: $");
				jteOutput.setContext("p", null);
				jteOutput.writeUserContent(order.getTotalAmount());
				jteOutput.writeContent("\n                </p>\n\n                <a href=\"/orders/");
				jteOutput.setContext("a", "href");
				jteOutput.writeUserContent(order.getId());
				jteOutput.setContext("a", null);
				jteOutput.writeContent("\">\n                    View Order Details\n                </a>\n\n            </div>\n\n            <hr>\n\n        ");
			}
			jteOutput.writeContent("\n\n    ");
		}
		jteOutput.writeContent("\n\n\n    <h2>Create a New Order</h2>\n\n    <form action=\"/orders\" method=\"POST\">\n\n        <label for=\"amount\">Initial Order Amount:</label>\n\n        <input type=\"number\"\n            id=\"amount\"\n            name=\"amount\"\n            step=\"0.01\"\n            min=\"0.01\"\n            required>\n\n        <button type=\"submit\">Create Order</button>\n\n    </form>\n\n</body>\n</html>\n\n");
	}
	public static void renderMap(gg.jte.html.HtmlTemplateOutput jteOutput, gg.jte.html.HtmlInterceptor jteHtmlInterceptor, java.util.Map<String, Object> params) {
		edu.cwi.data.User user = (edu.cwi.data.User)params.get("user");
		java.util.List<edu.cwi.data.Order> orders = (java.util.List<edu.cwi.data.Order>)params.get("orders");
		render(jteOutput, jteHtmlInterceptor, user, orders);
	}
}
