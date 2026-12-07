@param edu.cwi.data.User user
@param edu.cwi.data.Order order
@param java.util.List<edu.cwi.data.OrderItem> items

<!DOCTYPE html>
<html>
<head>
    <title>Order Details</title>
</head>
<body>

    <h1>Order #${order.getId()}</h1>

    <h2>Welcome, ${user.getFirstName()}!</h2>

    <p>Order Date:
        ${order.getOrderDate() == null ? "Not available" : order.getOrderDate().toString()}
    </p>

    <p>Total: $${order.getTotalAmount()}</p>

    <hr>

    <h2>Order Items</h2>

    @if(items.isEmpty())
        <p>This order does not have any items yet.</p>
    @else
        @for(var item : items)

            <div>
                <h3>${item.getItemName()}</h3>

                <p>Description: ${item.getItemDescription()}</p>

                <p>Price: $${item.getItemPrice()}</p>

                <p>Quantity: ${item.getQuantity()}</p>

                <p>Item Total: $${item.getTotal()}</p>

                <button
                    type="button"
                    onclick="deleteItem(${item.getId()})">
                    Delete Item
                </button>
            </div>

            <hr>

        @endfor
    @endif


    <h2>Add an Item</h2>

    <form action="/orders/${order.getId()}/items" method="POST">

        <div>
            <label for="itemName">Item Name:</label>
            <input type="text" id="itemName"
                   name="itemName" required>
        </div>

        <br>

        <div>
            <label for="itemDescription">Description:</label>
            <input type="text" id="itemDescription"
                   name="itemDescription">
        </div>

        <br>

        <div>
            <label for="itemPrice">Price:</label>
            <input type="number" id="itemPrice"
                   name="itemPrice" step="0.01"
                   min="0.01" required>
        </div>

        <br>

        <div>
            <label for="quantity">Quantity:</label>
            <input type="number" id="quantity"
                   name="quantity" min="1" required>
        </div>

        <br>

        <button type="submit">Add Item</button>

    </form>

    <br>

    <a href="/orders">Back to My Orders</a>

    <form action="/logout" method="POST">
        <button type="submit">Logout</button>
    </form>


    <script>

        async function deleteItem(itemId) {

            const response = await fetch(
                "/orders/items/" + itemId,
                {
                    method: "DELETE"
                }
            );

            if (response.redirected) {
                window.location.href = response.url;
            }
            else if (response.ok) {
                window.location.reload();
            }
            else {
                alert("Unable to delete item.");
            }
        }

    </script>

</body>
</html>
