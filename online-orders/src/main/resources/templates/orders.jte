@param edu.cwi.data.User user
@param java.util.List<edu.cwi.data.Order> orders

<!DOCTYPE html>
<html>
<head>
    <title>My Orders</title>
</head>
<body>

    <h1>Welcome, ${user.getFirstName()}!</h1>

    <h2>My Orders</h2>

    @if(orders.isEmpty())
        <p>You haven't placed any orders yet.</p>
    @else
        @for(var order : orders)
            <div>
                <h3>Order #${order.getId()}</h3>
                <p>Date: ${order.getOrderDate() == null ? "Not available" : order.getOrderDate().toString()}</p>
                <p>Total: $${order.getTotalAmount()}</p>
            </div>
        @endfor
    @endif

</body>
</html>
