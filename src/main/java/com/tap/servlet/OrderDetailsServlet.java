package com.tap.servlet;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import com.tap.DAOImpl.menuDAOImpl;
import com.tap.DAOImpl.orderitemDAOImpl;
import com.tap.model.menu;
import com.tap.model.orderitem;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/OrderDetailsServlet")
public class OrderDetailsServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response)
            throws ServletException, IOException {

        int orderId =
                Integer.parseInt(
                        request.getParameter("orderId"));

        orderitemDAOImpl orderDao =
                new orderitemDAOImpl();

        List<orderitem> orderItems =
                orderDao.getOrderItemsByOrderId(orderId);

        menuDAOImpl menuDao =
                new menuDAOImpl();

        List<menu> menuList =
                new ArrayList<>();

        for(orderitem oi : orderItems) {

            menu m =
                    menuDao.getMenu(
                            oi.getMenuId());

            menuList.add(m);
        }

        request.setAttribute(
                "orderItems",
                orderItems);

        request.setAttribute(
                "menuList",
                menuList);

        request.getRequestDispatcher(
                "orderdetails.jsp")
                .forward(request, response);
    }
}