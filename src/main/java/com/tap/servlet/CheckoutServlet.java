package com.tap.servlet;

import java.io.IOException;
import java.util.ArrayList;

import com.tap.DAOImpl.orderDAOImpl;
import com.tap.DAOImpl.orderitemDAOImpl;
import com.tap.model.CartItem;
import com.tap.model.order;
import com.tap.model.orderitem;
import com.tap.model.user;

import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/CheckoutServlet")
public class CheckoutServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response)
            throws IOException {

        HttpSession session = request.getSession(false);

        if(session == null) {
            response.getWriter().println("Session Expired");
            return;
        }

        ArrayList<CartItem> cart =
                (ArrayList<CartItem>) session.getAttribute("cart");

        if(cart == null || cart.isEmpty()) {
            response.getWriter().println("Cart is Empty");
            return;
        }

        user loggedUser =
                (user) session.getAttribute("loggedInUser");

        if(loggedUser == null) {
            response.getWriter().println("Please Login First");
            return;
        }

        String paymentMethod =
                request.getParameter("paymentMethod");

        double total = 0;

        for(CartItem item : cart) {
            total += item.getPrice() * item.getQuantity();
        }

        order o = new order();

        o.setUserId(loggedUser.getUserId());

        // TEMPORARY
        // Later we will fetch actual restaurantId
        o.setRestaurantId(1);

        o.setTotalAmount(total);

        o.setStatus("Placed");

        o.setPaymentMethod(paymentMethod);

        orderDAOImpl orderDao = new orderDAOImpl();

        int orderId = orderDao.addorder(o);

        System.out.println("Generated Order ID = " + orderId);

        orderitemDAOImpl orderItemDao =
                new orderitemDAOImpl();

        for(CartItem item : cart) {

            orderitem oi = new orderitem();

            oi.setOrderId(orderId);

            oi.setMenuId(item.getMenuId());

            oi.setQuantity(item.getQuantity());

            oi.setItemTotal(
                    item.getPrice() * item.getQuantity());

            orderItemDao.addorderitem(oi);
        }

        session.removeAttribute("cart");

        response.sendRedirect("success.jsp");
    }
}