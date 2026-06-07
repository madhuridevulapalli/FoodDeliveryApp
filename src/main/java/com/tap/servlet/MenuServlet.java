package com.tap.servlet;

import java.io.IOException;
import java.util.List;

import com.tap.DAOImpl.menuDAOImpl;
import com.tap.model.menu;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/MenuServlet")
public class MenuServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response)
            throws ServletException, IOException {

        int restaurantId =
                Integer.parseInt(
                        request.getParameter("restaurantId"));

        HttpSession session =
                request.getSession();

        session.setAttribute("restaurantId",
                             restaurantId);

        System.out.println(
                "Selected Restaurant ID = "
                + restaurantId);

        menuDAOImpl dao = new menuDAOImpl();

        List<menu> menuList =
                dao.getMenuByRestaurantId(restaurantId);

        request.setAttribute("menuList", menuList);

        request.getRequestDispatcher("menu.jsp")
               .forward(request, response);
    }
}