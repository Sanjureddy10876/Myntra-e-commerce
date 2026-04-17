<%@ page isELIgnored="false" %>

<!DOCTYPE html>
<html>
<head>
<title>Order Success</title>
</head>

<body style="font-family: Arial; text-align:center; padding:50px;">

    <div style="border:1px solid #eee; padding:30px; display:inline-block;">

        <h1 style="color:#28a745;">Order Confirmed</h1>

        <p>Your order has been placed successfully.</p>

        <h3 style="color:#ff3f6c;">${message}</h3>

        <br>

        <form action="getAllProducts" method="get">
            <button style="padding:10px 20px;">Continue Shopping</button>
        </form>

        <br><br>

        <form action="viewCart" method="get">
            <button style="padding:10px 20px;">View Cart</button>
        </form>

    </div>

</body>
</html>