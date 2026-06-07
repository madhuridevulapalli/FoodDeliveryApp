<%@ page import="com.tap.model.user" %>

<%
user u = (user)session.getAttribute("loggedInUser");

if(u == null){
    response.sendRedirect("login.html");
    return;
}
%>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>My Profile</title>

<link rel="stylesheet" href="css/style.css">

<style>

.profile-container{
    display:flex;
    justify-content:center;
    margin-top:50px;
}

.profile-card{
    width:500px;
    background:white;
    padding:30px;
    border-radius:15px;
    box-shadow:0 4px 15px rgba(0,0,0,0.2);
}

.profile-card h2{
    text-align:center;
    color:#ff5722;
    margin-bottom:30px;
}

.profile-row{
    margin-bottom:20px;
    padding:12px;
    border-bottom:1px solid #eee;
}

.label{
    font-weight:bold;
    color:#333;
    font-size:18px;
}

.value{
    color:#555;
    font-size:18px;
}

</style>

</head>
<body>

<div class="navbar">
    <a href="RestaurantServlet">Home</a>
    <a href="cart.jsp">Cart</a>
    <a href="MyOrdersServlet">My Orders</a>
    <a href="profile.jsp">Profile</a>
    <a href="LogoutServlet">Logout</a>
</div>

<div class="profile-container">

<div class="profile-card">

<h2>My Profile</h2>

<div class="profile-row">
    <span class="label">Name :</span>
    <span class="value"><%= u.getUserName() %></span>
</div>

<div class="profile-row">
    <span class="label">Email :</span>
    <span class="value"><%= u.getEmail() %></span>
</div>

<div class="profile-row">
    <span class="label">Address :</span>
    <span class="value"><%= u.getAddress() %></span>
</div>

<div class="profile-row">
    <span class="label">Role :</span>
    <span class="value"><%= u.getRole() %></span>
</div>

</div>

</div>

</body>
</html>