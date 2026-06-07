<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Home</title>

<link rel="stylesheet" href="css/style.css">

</head>
<body>


<div class="navbar">

    <a href="home.jsp">Home</a>

    <a href="RestaurantServlet">Restaurants</a>

    <a href="MyOrdersServlet">My Orders</a>

    <a href="profile.jsp">Profile</a>

</div>


<div class="hero">

    <h1>Food Delivered Fast</h1>

    <p>Order from your favourite restaurants</p>

</div>


<div class="container">

    <form action="SearchRestaurantServlet">

        <input
            type="text"
            name="keyword"
            placeholder="Search Restaurant">

        <input
            type="submit"
            value="Search"
            class="btn">

    </form>

</div>
</body>
</html>