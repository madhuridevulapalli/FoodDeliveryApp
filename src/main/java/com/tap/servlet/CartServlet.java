package com.tap.servlet;

import java.io.IOException;
import java.util.ArrayList;

import com.tap.DAOImpl.menuDAOImpl;
import com.tap.model.CartItem;
import com.tap.model.menu;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/CartServlet")
public class CartServlet extends HttpServlet {
	protected void doGet(HttpServletRequest request,
            HttpServletResponse response)
throws ServletException, IOException {

int menuId =
Integer.parseInt(request.getParameter("menuId"));
menuDAOImpl dao = new menuDAOImpl();

menu m = dao.getMenu(menuId);
CartItem item = new CartItem();

item.setMenuId(m.getMenuId());
item.setItemName(m.getItemName());
item.setPrice(m.getPrice());
item.setQuantity(1);
HttpSession session = request.getSession();

ArrayList<CartItem> cart =
(ArrayList<CartItem>) session.getAttribute("cart");

if(cart == null){
    cart = new ArrayList<CartItem>();
}

cart.add(item);

session.setAttribute("cart", cart);

System.out.println("Cart Size = " + cart.size());

System.out.println(item.getItemName());

System.out.println(m);
System.out.println(menuId);
response.sendRedirect("cart.jsp");
}
}