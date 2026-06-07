package com.tap.servlet;

import java.io.IOException;
import java.util.ArrayList;

import com.tap.model.CartItem;

import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

@WebServlet("/CartUpdateServlet")
public class CartUpdateServlet extends HttpServlet {

    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response)
            throws IOException {

        String action =
                request.getParameter("action");

        int menuId =
                Integer.parseInt(
                request.getParameter("menuId"));

        HttpSession session =
                request.getSession();

        ArrayList<CartItem> cart =
                (ArrayList<CartItem>)
                session.getAttribute("cart");

        if(cart != null) {

            for(int i=0;i<cart.size();i++) {

                CartItem item = cart.get(i);

                if(item.getMenuId() == menuId) {

                    if(action.equals("plus")) {

                        item.setQuantity(
                                item.getQuantity()+1);
                    }

                    else if(action.equals("minus")) {

                        if(item.getQuantity() > 1) {

                            item.setQuantity(
                                    item.getQuantity()-1);
                        }
                    }

                    else if(action.equals("remove")) {

                        cart.remove(i);
                    }

                    break;
                }
            }
        }

        session.setAttribute("cart", cart);

        response.sendRedirect("cart.jsp");
    }
}