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

    <p>Here are your current orders.</p>

    <hr>

    @if(orders.isEmpty())

        <p>You haven't placed any orders yet.</p>

    @else

        @for(var order : orders)

            <div>

                <h3>Order #${order.getId()}</h3>

                <p>
                    Date:
                    ${order.getOrderDate() == null ? "Not available" : order.getOrderDate().toString()}
                </p>

                <p>
                    Total: $${order.getTotalAmount()}
                </p>

                <a href="/orders/${order.getId()}">
                    View Order Details
                </a>

            </div>

            <hr>

        @endfor

    @endif


    <h2>Create a New Order</h2>

    <form action="/orders" method="POST">

        <button type="submit">Create New Order</button>

    </form>

</body>
</html>

