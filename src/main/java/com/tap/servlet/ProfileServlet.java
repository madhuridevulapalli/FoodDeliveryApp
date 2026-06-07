package com.tap.servlet;

import java.io.IOException;

import com.tap.model.user;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

@WebServlet("/ProfileServlet")
public class ProfileServlet extends HttpServlet {

    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session =
                request.getSession(false);

        user u =
                (user)session.getAttribute("loggedInUser");

        request.setAttribute("user", u);

        request.getRequestDispatcher("profile.jsp")
               .forward(request,response);
    }
}