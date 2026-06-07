<%@ page import="java.util.List" %>
<%@ page import="com.tap.model.menu" %>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Menu</title>

<link rel="stylesheet" href="css/style.css">

<style>

.menu-container{
    display:flex;
    flex-wrap:wrap;
    justify-content:center;
    gap:20px;
    padding:20px;
}

.menu-card{
    width:300px;
    background:white;
    border-radius:12px;
    overflow:hidden;
    box-shadow:0 4px 10px rgba(0,0,0,0.2);
    transition:0.3s;
}

.menu-card:hover{
    transform:scale(1.03);
}

.menu-card img{
    width:100%;
    height:220px;
    object-fit:cover;
}

.menu-body{
    padding:15px;
}

.price{
    color:green;
    font-weight:bold;
    font-size:18px;
}

.category{
    background:#ff6b35;
    color:white;
    padding:5px 10px;
    border-radius:20px;
    display:inline-block;
}

.btn{
    background:#ff6b35;
    color:white;
    border:none;
    padding:10px 15px;
    border-radius:5px;
    cursor:pointer;
    text-decoration:none;
}

.btn:hover{
    background:#e85d04;
}

</style>

</head>

<body>
<div class="navbar">
    <a href="restaurant">Home</a>
    <a href="cart.jsp">Cart</a>
    <a href="profile.jsp">Profile</a>
    <a href="LogoutServlet">Logout</a>
</div>
<h1 class="title">Explore Our Menu</h1>
<div class="menu-container">

<%
List<menu> menuList =
(List<menu>)request.getAttribute("menuList");

if(menuList != null){

    for(menu m : menuList){

        String image="images/banner.jpg";

        if(m.getItemName().equalsIgnoreCase("Pizza")){
            image="images/Pizza.jpg";
        }
        else if(m.getItemName().equalsIgnoreCase("Chicken Biryani")){
            image="images/chikenbiriyani.jpg";
        }
        else if(m.getItemName().equalsIgnoreCase("Mutton Biryani")){
            image="images/MuttonBiryani.jpg";
        }
        else if(m.getItemName().equalsIgnoreCase("Chicken 65")){
            image="images/Chicken65.jpg";
        }else if(m.getItemName().equalsIgnoreCase("Burger")){
            image="images/Burger.jpg";
        }
        else if(m.getItemName().equalsIgnoreCase("Cheese Burst Pizza")){
            image="images/CheeseBurstPizza.jpg";
        }
        else if(m.getItemName().equalsIgnoreCase("Veg Pizza")){
            image="images/VegPizza.jpg";
        }
        else if(m.getItemName().equalsIgnoreCase("French Fries")){
            image="images/FrenchFries.jpg";
        }
        else if(m.getItemName().equalsIgnoreCase("Garlic Bread")){
            image="images/GarlicBread.jpg";
        }
        else if(m.getItemName().equalsIgnoreCase("Zinger Burger")){
            image="images/ZingerBurger.jpg";
        }
        else if(m.getItemName().equalsIgnoreCase("Hot Wings")){
            image="images/HotWings.jpg";
        }
        else if(m.getItemName().equalsIgnoreCase("Chicken Bucket")){
            image="images/ChickenBucket.png";
        }
        else if(m.getItemName().equalsIgnoreCase("Veg Whopper")){
            image="images/VegWhopper.jpg";
        }
        else if(m.getItemName().equalsIgnoreCase("Whopper")){
            image="images/Whopper.jpg";
        }
        else if(m.getItemName().equalsIgnoreCase("Masala Dosa")){
            image="images/MasalaDosa.jpg";
        }
        else if(m.getItemName().equalsIgnoreCase("Idli")){
            image="images/Idli.jpg";
        }
        else if(m.getItemName().equalsIgnoreCase("Poori")){
            image="images/Poori.jpg";
        }
        
%>

<div class="menu-card">

    <img src="<%= image %>">

    <div class="menu-body">

        <h3><%= m.getItemName() %></h3>

        <p>
            <%= m.getDescription() %>
        </p>

        <p class="price">
            ₹ <%= m.getPrice() %>
        </p>

        <p class="category">
            <%= m.getCategory() %>
        </p>

        <br><br>

        <a class="btn"
           href="CartServlet?menuId=<%= m.getMenuId() %>">
            Add To Cart
        </a>

    </div>

</div>

<%
    }
}
else{
%>

<h2 align="center">No Menu Items Found</h2>

<%
}
%>

</div>

</body>
</html>