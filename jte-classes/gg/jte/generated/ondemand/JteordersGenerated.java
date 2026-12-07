package gg.jte.generated.ondemand;
@SuppressWarnings("unchecked")
public final class JteordersGenerated {
	public static final String JTE_NAME = "orders.jte";
	public static final int[] JTE_LINE_INFO = {1,1,1,1,1,11,11,11,11,15,15,17,17,18,18,20,20,20,21,21,21,22,22,22,24,24,25,25,29,29,29,1,2,2,2,2};
	public static void render(gg.jte.html.HtmlTemplateOutput jteOutput, gg.jte.html.HtmlInterceptor jteHtmlInterceptor, edu.cwi.data.User user, java.util.List<edu.cwi.data.Order> orders) {
		jteOutput.writeContent("\n<!DOCTYPE html>\n<html>\n<head>\n    <title>My Orders</title>\n</head>\n<body>\n\n    <h1>Welcome, ");
		jteOutput.setContext("h1", null);
		jteOutput.writeUserContent(user.getFirstName());
		jteOutput.writeContent("!</h1>\n\n    <h2>My Orders</h2>\n\n    ");
		if (orders.isEmpty()) {
			jteOutput.writeContent("\n        <p>You haven't placed any orders yet.</p>\n    ");
		} else {
			jteOutput.writeContent("\n        ");
			for (var order : orders) {
				jteOutput.writeContent("\n            <div>\n                <h3>Order #");
				jteOutput.setContext("h3", null);
				jteOutput.writeUserContent(order.getId());
				jteOutput.writeContent("</h3>\n                <p>Date: ");
				jteOutput.setContext("p", null);
				jteOutput.writeUserContent(order.getOrderDate() == null ? "Not available" : order.getOrderDate().toString());
				jteOutput.writeContent("</p>\n                <p>Total: $");
				jteOutput.setContext("p", null);
				jteOutput.writeUserContent(order.getTotalAmount());
				jteOutput.writeContent("</p>\n            </div>\n        ");
			}
			jteOutput.writeContent("\n    ");
		}
		jteOutput.writeContent("\n\n</body>\n</html>\n");
	}
	public static void renderMap(gg.jte.html.HtmlTemplateOutput jteOutput, gg.jte.html.HtmlInterceptor jteHtmlInterceptor, java.util.Map<String, Object> params) {
		edu.cwi.data.User user = (edu.cwi.data.User)params.get("user");
		java.util.List<edu.cwi.data.Order> orders = (java.util.List<edu.cwi.data.Order>)params.get("orders");
		render(jteOutput, jteHtmlInterceptor, user, orders);
	}
}
