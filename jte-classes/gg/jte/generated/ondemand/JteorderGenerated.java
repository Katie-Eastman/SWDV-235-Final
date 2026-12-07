package gg.jte.generated.ondemand;
@SuppressWarnings("unchecked")
public final class JteorderGenerated {
	public static final String JTE_NAME = "order.jte";
	public static final int[] JTE_LINE_INFO = {0,0,0,0,0,11,11,11,11,13,13,13,16,16,16,19,19,19,25,25,27,27,28,28,31,31,31,33,33,33,35,35,35,37,37,37,39,39,39,43,43,43,43,50,50,51,51,56,56,56,56,130,130,130,0,1,2,2,2,2};
	public static void render(gg.jte.html.HtmlTemplateOutput jteOutput, gg.jte.html.HtmlInterceptor jteHtmlInterceptor, edu.cwi.data.User user, edu.cwi.data.Order order, java.util.List<edu.cwi.data.OrderItem> items) {
		jteOutput.writeContent("\n<!DOCTYPE html>\n<html>\n<head>\n    <title>Order Details</title>\n</head>\n<body>\n\n    <h1>Order #");
		jteOutput.setContext("h1", null);
		jteOutput.writeUserContent(order.getId());
		jteOutput.writeContent("</h1>\n\n    <h2>Welcome, ");
		jteOutput.setContext("h2", null);
		jteOutput.writeUserContent(user.getFirstName());
		jteOutput.writeContent("!</h2>\n\n    <p>Order Date:\n        ");
		jteOutput.setContext("p", null);
		jteOutput.writeUserContent(order.getOrderDate() == null ? "Not available" : order.getOrderDate().toString());
		jteOutput.writeContent("\n    </p>\n\n    <p>Total: $");
		jteOutput.setContext("p", null);
		jteOutput.writeUserContent(order.getTotalAmount());
		jteOutput.writeContent("</p>\n\n    <hr>\n\n    <h2>Order Items</h2>\n\n    ");
		if (items.isEmpty()) {
			jteOutput.writeContent("\n        <p>This order does not have any items yet.</p>\n    ");
		} else {
			jteOutput.writeContent("\n        ");
			for (var item : items) {
				jteOutput.writeContent("\n\n            <div>\n                <h3>");
				jteOutput.setContext("h3", null);
				jteOutput.writeUserContent(item.getItemName());
				jteOutput.writeContent("</h3>\n\n                <p>Description: ");
				jteOutput.setContext("p", null);
				jteOutput.writeUserContent(item.getItemDescription());
				jteOutput.writeContent("</p>\n\n                <p>Price: $");
				jteOutput.setContext("p", null);
				jteOutput.writeUserContent(item.getItemPrice());
				jteOutput.writeContent("</p>\n\n                <p>Quantity: ");
				jteOutput.setContext("p", null);
				jteOutput.writeUserContent(item.getQuantity());
				jteOutput.writeContent("</p>\n\n                <p>Item Total: $");
				jteOutput.setContext("p", null);
				jteOutput.writeUserContent(item.getTotal());
				jteOutput.writeContent("</p>\n\n                <button\n                    type=\"button\"\n                    onclick=\"deleteItem(");
				jteOutput.setContext("button", "onclick");
				jteOutput.writeUserContent(item.getId());
				jteOutput.setContext("button", null);
				jteOutput.writeContent(")\">\n                    Delete Item\n                </button>\n            </div>\n\n            <hr>\n\n        ");
			}
			jteOutput.writeContent("\n    ");
		}
		jteOutput.writeContent("\n\n\n    <h2>Add an Item</h2>\n\n    <form action=\"/orders/");
		jteOutput.setContext("form", "action");
		jteOutput.writeUserContent(order.getId());
		jteOutput.setContext("form", null);
		jteOutput.writeContent("/items\" method=\"POST\">\n\n        <div>\n            <label for=\"itemName\">Item Name:</label>\n            <input type=\"text\" id=\"itemName\"\n                   name=\"itemName\" required>\n        </div>\n\n        <br>\n\n        <div>\n            <label for=\"itemDescription\">Description:</label>\n            <input type=\"text\" id=\"itemDescription\"\n                   name=\"itemDescription\">\n        </div>\n\n        <br>\n\n        <div>\n            <label for=\"itemPrice\">Price:</label>\n            <input type=\"number\" id=\"itemPrice\"\n                   name=\"itemPrice\" step=\"0.01\"\n                   min=\"0.01\" required>\n        </div>\n\n        <br>\n\n        <div>\n            <label for=\"quantity\">Quantity:</label>\n            <input type=\"number\" id=\"quantity\"\n                   name=\"quantity\" min=\"1\" required>\n        </div>\n\n        <br>\n\n        <button type=\"submit\">Add Item</button>\n\n    </form>\n\n    <br>\n\n    <a href=\"/orders\">Back to My Orders</a>\n\n    <form action=\"/logout\" method=\"POST\">\n        <button type=\"submit\">Logout</button>\n    </form>\n\n\n    <script>\n\n        async function deleteItem(itemId) {\n\n            const response = await fetch(\n                \"/orders/items/\" + itemId,\n                {\n                    method: \"DELETE\"\n                }\n            );\n\n            if (response.redirected) {\n                window.location.href = response.url;\n            }\n            else if (response.ok) {\n                window.location.reload();\n            }\n            else {\n                alert(\"Unable to delete item.\");\n            }\n        }\n\n    </script>\n\n</body>\n</html>\n");
	}
	public static void renderMap(gg.jte.html.HtmlTemplateOutput jteOutput, gg.jte.html.HtmlInterceptor jteHtmlInterceptor, java.util.Map<String, Object> params) {
		edu.cwi.data.User user = (edu.cwi.data.User)params.get("user");
		edu.cwi.data.Order order = (edu.cwi.data.Order)params.get("order");
		java.util.List<edu.cwi.data.OrderItem> items = (java.util.List<edu.cwi.data.OrderItem>)params.get("items");
		render(jteOutput, jteHtmlInterceptor, user, order, items);
	}
}
