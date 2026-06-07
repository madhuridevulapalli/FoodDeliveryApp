<%@ page import="java.util.ArrayList" %>
<%@ page import="com.tap.model.CartItem" %>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Cart</title>

<link rel="stylesheet" href="css/style.css">

</head>
<body>

<div class="navbar">
    <a href="RestaurantServlet">Home</a>
    <a href="cart.jsp">Cart</a>
    <a href="profile.jsp">Profile</a>
    <a href="LogoutServlet">Logout</a>
</div>

<h1 class="title">Your Cart</h1>

<div class="cart-container">

<%
ArrayList<CartItem> cart =
(ArrayList<CartItem>)session.getAttribute("cart");

double total = 0;

if(cart != null && !cart.isEmpty()){

    for(CartItem c : cart){

        double itemTotal =
                c.getPrice() * c.getQuantity();

        total += itemTotal;
%>

<div class="cart-item">

    <h3><%= c.getItemName() %></h3>

    <p>
        Price : &#8377;<%= c.getPrice() %>
    </p>

    <p>
        Quantity : <%= c.getQuantity() %>
    </p>

    <div class="cart-actions">

        <a href="CartUpdateServlet?action=plus&menuId=<%=c.getMenuId()%>">
            +
        </a>

        <a href="CartUpdateServlet?action=minus&menuId=<%=c.getMenuId()%>">
            -
        </a>

        <a href="CartUpdateServlet?action=remove&menuId=<%=c.getMenuId()%>">
            Remove
        </a>

    </div>

    <br>

    <p>
        Subtotal : &#8377;<%= itemTotal %>
    </p>

    <p class="available">
        Available
    </p>

</div>

<%
    }
%>

<div class="total-box">

    <h2>
        Total Amount : &#8377;<%= total %>
    </h2>

    <a href="checkout.jsp" class="btn">
        Place Order
    </a>

</div>

<%
}
else{
%>

<h2>Your Cart is Empty</h2>

<a href="RestaurantServlet" class="btn">
    Continue Shopping
</a>

<%
}
%>

</div>

</body>
</html>