<%@ page import="java.util.List" %>
<%@ page import="com.tap.model.Restaurant" %>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Restaurants</title>

<link rel="stylesheet" href="css/style.css">

</head>

<body>
<div class="navbar">
    <a href="restaurant">Home</a>
    <a href="cart.jsp">Cart</a>
    <a href="profile.jsp">Profile</a>
    <a href="LogoutServlet">Logout</a>
</div>
<h1 class="title">Available Restaurants</h1>

<div class="restaurant-container">

<%
List<Restaurant> list =
(List<Restaurant>)request.getAttribute("restaurantList");

for(Restaurant r : list){

    String image = "images/banner.jpg";

    if(r.getName().equalsIgnoreCase("Paradise Biryani")){
        image = "images/paradise.jpg";
    }
    else if(r.getName().equalsIgnoreCase("Dominos Pizza")){
        image = "images/dominos.jpg";
    }
    else if(r.getName().equalsIgnoreCase("KFC")){
        image = "images/kfc.jpg";
    }
    else if(r.getName().equalsIgnoreCase("Burger King")){
        image = "images/Burger.png";
    }
    else if(r.getName().equalsIgnoreCase("Mehfil Restaurant")){
        image = "images/Mehfil.jpg";
    }
%>

<div class="card">

    <img src="<%= image %>" alt="Restaurant Image">

    <div class="card-body">

        <h3><%= r.getName() %></h3>

        <p>
            Cuisine :
            <%= r.getCuisineType() %>
        </p>

        <p>
            Delivery :
            <%= r.getDeliveryTime() %> mins
        </p>

        <p>
            Address :
            <%= r.getAddress() %>
        </p>

        <p class="rating">
            ★ <%= r.getRating() %>
        </p>

        <a href="MenuServlet?restaurantId=<%= r.getRestaurantId() %>">
            <button class="btn">
                View Menu
            </button>
        </a>

    </div>

</div>

<%
}
%>

</div>

</body>
</html>