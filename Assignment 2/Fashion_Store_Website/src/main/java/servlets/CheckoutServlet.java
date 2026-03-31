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
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Map;

/**
 *
 * @author root
 */
@WebServlet(name = "CheckoutServlet", urlPatterns = {"/CheckoutServlet"})
public class CheckoutServlet extends HttpServlet {

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession();
        // Retrieve the Map<ProductID, Quantity> from session
//    Map<Integer, Integer> cart = (Map<Integer, Integer>) session.getAttribute("cart");
//    
//    if (cart == null || cart.isEmpty()) {
//        response.sendRedirect("ProductServlet"); 
//        return;
//    }

// Inside doPost...
        Map<Integer, Integer> cart = (Map<Integer, Integer>) session.getAttribute("cart");

        if (cart == null || cart.isEmpty()) {
            // Check if we just came from a successful order
            if (request.getAttribute("message") != null) {
                request.getRequestDispatcher("OrderSuccess.jsp").forward(request, response);
            } else {
                response.sendRedirect("ProductServlet?error=empty");
            }
            return;
        }

        Connection con = null;
        try {
            con = DBConnection.getConnection();
            con.setAutoCommit(false); // Start Transaction

            // 1. Insert into order_master
            // Fields: order_datetime, session_id, payment_mode, tax, total_amount, order_status
            String orderSQL = "INSERT INTO order_master (order_datetime, session_id, payment_mode, tax, total_amount, order_status) VALUES (CURRENT_TIMESTAMP, ?, 'Cash', 0.0, ?, 'Success')";

            PreparedStatement psOrder = con.prepareStatement(orderSQL, PreparedStatement.RETURN_GENERATED_KEYS);
            psOrder.setString(1, session.getId());
            psOrder.setDouble(2, 0.0); // Temporary total, updated later
            psOrder.executeUpdate();

            // Get the auto-generated order_id
            ResultSet rs = psOrder.getGeneratedKeys();
            int orderId = 0;
            if (rs.next()) {
                orderId = rs.getInt(1);
            }

            double finalTotal = 0;

            // 2. Prepare statements for the loop
            String priceSQL = "SELECT price FROM product_master WHERE product_id = ?";
            String detailSQL = "INSERT INTO order_details (order_id, product_id, product_price, discount, quantity) VALUES (?, ?, ?, 0.0, ?)";
            String stockSQL = "UPDATE product_master SET stock = stock - ? WHERE product_id = ?";

            for (Map.Entry<Integer, Integer> entry : cart.entrySet()) {
                int pid = entry.getKey();
                int qty = entry.getValue();

                // A. Get Price from product_master
                PreparedStatement psPrice = con.prepareStatement(priceSQL);
                psPrice.setInt(1, pid);
                ResultSet rsPrice = psPrice.executeQuery();
                double unitPrice = 0;
                if (rsPrice.next()) {
                    unitPrice = rsPrice.getDouble("price");
                }
                finalTotal += (unitPrice * qty);

                // B. Insert into order_details
                PreparedStatement psDetail = con.prepareStatement(detailSQL);
                psDetail.setInt(1, orderId);
                psDetail.setInt(2, pid);
                psDetail.setDouble(3, unitPrice);
                psDetail.setInt(4, qty);
                psDetail.executeUpdate();

                // C. Update stock in product_master
                PreparedStatement psStock = con.prepareStatement(stockSQL);
                psStock.setInt(1, qty);
                psStock.setInt(2, pid);
                psStock.executeUpdate();
            }

            // 3. Update the final total_amount in order_master
            String updateTotalSQL = "UPDATE order_master SET total_amount = ? WHERE order_id = ?";
            PreparedStatement psUpdateTotal = con.prepareStatement(updateTotalSQL);
            psUpdateTotal.setDouble(1, finalTotal);
            psUpdateTotal.setInt(2, orderId);
            psUpdateTotal.executeUpdate();

            // 4. Commit everything
            con.commit();

            // Clear cart and notify user
            session.removeAttribute("cart");
            request.setAttribute("message", "Bill Generated! Total: $" + finalTotal + " Order ID: " + orderId);
            request.getRequestDispatcher("OrderSuccess.jsp").forward(request, response);

        } catch (Exception e) {
            if (con != null) {
                try {
                    con.rollback();
                } catch (SQLException ex) {
                    ex.printStackTrace();
                }
            }
            e.printStackTrace();
            response.getWriter().println("Error processing checkout: " + e.getMessage());
        } finally {
            if (con != null) {
                try {
                    con.close();
                } catch (SQLException e) {
                    e.printStackTrace();
                }
            }
        }
    }

}
