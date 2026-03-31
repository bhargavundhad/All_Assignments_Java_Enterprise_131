/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/JSP_Servlet/Servlet.java to edit this template
 */
package servlets;

import java.io.IOException;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import java.util.Map;

/**
 *
 * @author root
 */
@WebServlet(name = "ManageCartServlet", urlPatterns = {"/ManageCartServlet"})
public class ManageCartServlet extends HttpServlet {

   protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String action = request.getParameter("action");
        int pid = Integer.parseInt(request.getParameter("pid"));
        HttpSession session = request.getSession();
        Map<Integer, Integer> cart = (Map<Integer, Integer>) session.getAttribute("cart");

        if (cart != null && cart.containsKey(pid)) {
            if ("delete".equals(action)) {
                cart.remove(pid);
            } else if ("update".equals(action)) {
                int newQty = Integer.parseInt(request.getParameter("qty"));
                if (newQty > 0) cart.put(pid, newQty);
                else cart.remove(pid);
            }
        }
        session.setAttribute("cart", cart);
        response.sendRedirect("ViewCart.jsp"); // Create a small JSP to show current cart
    }

}
