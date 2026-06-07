<%@ page import="java.util.*" %>
<%@ page import="com.tap.model.order" %>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>My Orders</title>

<link rel="stylesheet" href="css/style.css">

<style>

.orders-container{
    width:80%;
    margin:auto;
    padding:20px;
}

.order-card{
    background:white;
    padding:20px;
    margin-bottom:20px;
    border-radius:12px;
    box-shadow:0 4px 12px rgba(0,0,0,0.15);
}

.order-card h3{
    color:#ff5722;
}

.order-status{
    display:inline-block;
    background:#d4edda;
    color:#155724;
    padding:6px 12px;
    border-radius:20px;
}

.view-btn{
    display:inline-block;
    background:#ff5722;
    color:white;
    padding:10px 15px;
    text-decoration:none;
    border-radius:8px;
    margin-top:10px;
}

.view-btn:hover{
    background:#e64a19;
}

</style>

</head>
<body>

<div class="navbar">
    <a href="RestaurantServlet">Home</a>
    <a href="cart.jsp">Cart</a>
    <a href="profile.jsp">Profile</a>
    <a href="LogoutServlet">Logout</a>
</div>

<h1 class="title">My Orders</h1>

<div class="orders-container">

<%
List<order> orders =
(List<order>)request.getAttribute("orders");

if(orders != null && !orders.isEmpty()){

for(order o : orders){
%>

<div class="order-card">

<h3>
Order #<%= o.getOrderId() %>
</h3>

<p>
Amount :
<strong>
&#8377;<%= o.getTotalAmount() %>
</strong>
</p>

<p>
Status :
<span class="order-status">
<%= o.getStatus() %>
</span>
</p>

<p>
Payment Method :
<%= o.getPaymentMethod() %>
</p>

<a class="view-btn"
href="OrderDetailsServlet?orderId=<%=o.getOrderId()%>">

View Details

</a>

</div>

<%
}
}
else{
%>

<h2 align="center">
No Orders Found
</h2>

<%
}
%>

</div>

</body>
</html>