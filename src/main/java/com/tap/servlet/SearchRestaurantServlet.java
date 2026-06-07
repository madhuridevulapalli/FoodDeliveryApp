package com.tap.servlet;

import java.io.IOException;
import java.util.List;

import com.tap.DAOImpl.RestaurantDAOImpl;
import com.tap.model.Restaurant;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/SearchRestaurantServlet")
public class SearchRestaurantServlet
extends HttpServlet {

    protected void doGet(
            HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        String keyword =
                request.getParameter("keyword");

        RestaurantDAOImpl dao =
                new RestaurantDAOImpl();

        List<Restaurant> list =
                dao.searchRestaurant(keyword);

        request.setAttribute(
                "restaurantList",
                list);

        request.getRequestDispatcher(
                "restaurant.jsp")
                .forward(
                        request,
                        response);
    }
}