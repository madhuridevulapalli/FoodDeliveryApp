<%@ page import="java.util.List"%>
<%@ page import="com.tap.model.orderitem"%>
<%@ page import="com.tap.model.menu"%>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Order Details</title>
</head>
<body>

<h2>Order Details</h2>

<%
List<orderitem> orderItems =
(List<orderitem>)request.getAttribute(
        "orderItems");

List<menu> menuList =
(List<menu>)request.getAttribute(
        "menuList");

double grandTotal = 0;

if(orderItems != null &&
   menuList != null) {

    for(int i=0;
        i<orderItems.size();
        i++) {

        orderitem oi =
                orderItems.get(i);

        menu m =
                menuList.get(i);

        grandTotal +=
                oi.getItemTotal();
%>

<hr>

<h3>
<%= m.getItemName() %>
</h3>

<p>
Quantity :
<%= oi.getQuantity() %>
</p>

<p>
Price :
Rs.<%= m.getPrice() %>
</p>

<p>
Item Total :
Rs.<%= oi.getItemTotal() %>
</p>

<%
    }
}
%>

<hr>

<h2>
Grand Total :
Rs.<%= grandTotal %>
</h2>

<br>

<a href="MyOrdersServlet">
Back To My Orders
</a>

</body>
</html>