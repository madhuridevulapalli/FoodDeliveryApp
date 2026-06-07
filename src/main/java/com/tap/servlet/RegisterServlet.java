package com.tap.servlet;

import java.io.IOException;

import com.tap.DAOImpl.userDAOImpl;
import com.tap.model.user;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/registerServlet")
public class RegisterServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        try {

            String username = req.getParameter("username");
            String email = req.getParameter("email");
            String password = req.getParameter("password");
            String address = req.getParameter("address");
            String role = req.getParameter("role");

            System.out.println("Username : " + username);
            System.out.println("Email    : " + email);
            System.out.println("Password : " + password);
            System.out.println("Address  : " + address);
            System.out.println("Role     : " + role);

            user u = new user(
                    username,
                    password,
                    email,
                    address,
                    role);

            userDAOImpl dao = new userDAOImpl();

            int result = dao.insert(u);

            System.out.println("Insert Result = " + result);

            if (result > 0) {
                resp.getWriter().println("Registration Successful");
            } else {
                resp.getWriter().println("Registration Failed");
            }

        } catch (Exception e) {
            e.printStackTrace();
            resp.getWriter().println("Error : " + e.getMessage());
        }
    }
}