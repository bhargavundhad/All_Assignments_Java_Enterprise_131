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
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 *
 * @author root
 */
@WebServlet(name = "AdminServlet", urlPatterns = {"/AdminServlet"})
public class AdminServlet extends HttpServlet {

    // GET handles displaying the list of products (The "Find" and "List" requirement)
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String action = request.getParameter("action");

        // Handle Delete Action
        if ("delete".equals(action)) {
            int id = Integer.parseInt(request.getParameter("id"));
            try (Connection con = DBConnection.getConnection()) {
                PreparedStatement ps = con.prepareStatement("DELETE FROM product_master WHERE product_id=?");
                ps.setInt(1, id);
                ps.executeUpdate();
            } catch (Exception e) {
                e.printStackTrace();
            }
        }

        // Fetch Data for the Table
        List<Map<String, Object>> adminProductList = new ArrayList<>();
        try (Connection con = DBConnection.getConnection()) {
            String query = "SELECT * FROM product_master";
            ResultSet rs = con.prepareStatement(query).executeQuery();

            while (rs.next()) {
                Map<String, Object> p = new HashMap<>();
                p.put("id", rs.getInt("product_id"));
                p.put("name", rs.getString("product_name"));
                p.put("price", rs.getDouble("price"));
                p.put("unit", rs.getString("unit"));
                p.put("stock", rs.getInt("stock"));
                adminProductList.add(p);
            }

            // 1. Stock Report Logic
            List<Map<String, Object>> stockReport = new ArrayList<>();
            ResultSet rsStock = con.prepareStatement("SELECT product_name, stock FROM product_master").executeQuery();
// ... loop and add to list ...
            request.setAttribute("stockReport", stockReport);

// 2. Frequent Clients Logic (Visited > 5 times)
// This assumes you link user_id to session_id in your visitor_logs
            String freqSql = "SELECT u.username, COUNT(v.session_id) as visits "
                    + "FROM user_master u JOIN visitor_logs v ON u.user_id = v.user_id "
                    + "GROUP BY u.user_id HAVING visits > 5";

            request.setAttribute("adminProducts", adminProductList);
            request.getRequestDispatcher("admin_manage.jsp").forward(request, response);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // Handles Adding New Products
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        // Capture all form inputs
        String name = request.getParameter("pname");
        double price = Double.parseDouble(request.getParameter("price"));
        String unit = request.getParameter("unit"); // e.g., 'Piece', 'Kg', 'Box'
        double discount = Double.parseDouble(request.getParameter("discount"));
        String image = request.getParameter("image"); // e.g., 'shirt.jpg'
        int catId = Integer.parseInt(request.getParameter("cat_id"));
        int stock = Integer.parseInt(request.getParameter("stock"));

        try (Connection con = DBConnection.getConnection()) {
            // Updated SQL to match your exact schema
            String sql = "INSERT INTO product_master (product_name, price, unit, discount, image, category_id, stock) VALUES (?, ?, ?, ?, ?, ?, ?)";
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, name);
            ps.setDouble(2, price);
            ps.setString(3, unit);
            ps.setDouble(4, discount);
            ps.setString(5, image);
            ps.setInt(6, catId);
            ps.setInt(7, stock);

            ps.executeUpdate();

            // Critical: Redirect to the Servlet's GET method to refresh the list
            response.sendRedirect("AdminServlet");
        } catch (Exception e) {
            e.printStackTrace();
            response.getWriter().println("Database Error: " + e.getMessage());
        }
    }

    private void deleteProduct(HttpServletRequest request) {
        int id = Integer.parseInt(request.getParameter("id"));
        try (Connection con = DBConnection.getConnection()) {
            String sql = "DELETE FROM product_master WHERE product_id = ?";
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setInt(1, id);
            ps.executeUpdate();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

}
