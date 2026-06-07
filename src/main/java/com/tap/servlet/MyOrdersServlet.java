package com.tap.servlet;

import java.io.IOException;
import java.util.List;

import com.tap.DAOImpl.orderDAOImpl;
import com.tap.model.order;
import com.tap.model.user;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

@WebServlet("/MyOrdersServlet")
public class MyOrdersServlet extends HttpServlet {

    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session =
                request.getSession(false);

        user loggedUser =
                (user) session.getAttribute(
                        "loggedInUser");

        orderDAOImpl dao =
                new orderDAOImpl();

        List<order> orders =
                dao.getOrdersByUserId(
                        loggedUser.getUserId());

        request.setAttribute("orders", orders);

        request.getRequestDispatcher(
                "myorders.jsp")
                .forward(request, response);
    }
}