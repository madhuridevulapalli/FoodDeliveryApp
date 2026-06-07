package com.tap.servlet;

import java.io.IOException;

import com.tap.DAOImpl.userDAOImpl;
import com.tap.model.user;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/loginServlet")
public class LoginServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest req,
                          HttpServletResponse resp)
            throws ServletException, IOException {

        String email = req.getParameter("email");
        String password = req.getParameter("password");

        userDAOImpl dao = new userDAOImpl();

        user u = dao.login(email, password);

        if (u != null) {

            HttpSession session = req.getSession();

            session.setAttribute("loggedInUser", u);

            System.out.println("Logged User ID = "
                    + u.getUserId());

            resp.sendRedirect("home.jsp");

        } else {

            resp.getWriter().println(
                    "Invalid Email or Password");
        }
    }
}