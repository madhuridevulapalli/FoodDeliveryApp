<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Checkout</title>

<link rel="stylesheet" href="css/style.css">

<style>

.checkout-container{
    width:500px;
    margin:80px auto;
}

.checkout-card{
    background:white;
    padding:30px;
    border-radius:15px;
    box-shadow:0 4px 15px rgba(0,0,0,0.2);
}

.checkout-card h1{
    text-align:center;
    color:#ff5722;
    margin-bottom:25px;
}

.form-group{
    margin-bottom:20px;
}

.form-group label{
    font-size:18px;
    font-weight:bold;
}

.form-group select{
    width:100%;
    padding:12px;
    margin-top:10px;
    border-radius:8px;
}

.place-order-btn{
    width:100%;
    padding:14px;
    background:#28a745;
    color:white;
    border:none;
    border-radius:8px;
    font-size:18px;
    cursor:pointer;
}

.place-order-btn:hover{
    background:#218838;
}

</style>

</head>
<body>

<div class="navbar">
    <a href="RestaurantServlet">Home</a>
    <a href="cart.jsp">Cart</a>
    <a href="MyOrdersServlet">My Orders</a>
    <a href="LogoutServlet">Logout</a>
</div>

<div class="checkout-container">

<div class="checkout-card">

<h1>Checkout</h1>

<form action="CheckoutServlet" method="post">

<div class="form-group">

<label>Payment Method</label>

<select name="paymentMethod">

<option>Cash On Delivery</option>

<option>UPI</option>

<option>Card</option>

</select>

</div>

<input type="submit"
       value="Place Order"
       class="place-order-btn">

</form>

</div>

</div>

</body>
</html>