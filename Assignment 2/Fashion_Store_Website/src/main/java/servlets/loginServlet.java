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

/**
 *
 * @author root
 */
@WebServlet(name = "loginServlet", urlPatterns = {"/loginServlet"})
public class loginServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String em = request.getParameter("email");
        String ps = request.getParameter("password");

        // Using try-with-resources to ensure auto-closing of resources
        try (Connection con = DBConnection.getConnection()) {

            String query = "SELECT * FROM user_master WHERE email=? AND password=?";
            PreparedStatement ps1 = con.prepareStatement(query);
            ps1.setString(1, em);
            ps1.setString(2, ps);

            var rs = ps1.executeQuery();

            if (rs.next()) {
                // 1. Success: Extract data
                int uid = rs.getInt("user_id");
                String uname = rs.getString("username");

                // 2. Create Session and store data
                HttpSession session = request.getSession();
                session.setAttribute("user_id", uid);
                session.setAttribute("username", uname);

// 1. BIRTHDAY CHECK (Assignment Requirement)
                java.sql.Date dob = rs.getDate("DOB");
                if (dob != null) {
                    java.time.LocalDate today = java.time.LocalDate.now();
                    java.time.LocalDate birthDate = dob.toLocalDate();
                    if (today.getMonth() == birthDate.getMonth() && today.getDayOfMonth() == birthDate.getDayOfMonth()) {
                        // Here you would normally call a Mail Utility. For the assignment, use an attribute:
                        session.setAttribute("birthdayMessage", "Happy Birthday! A special coupon has been sent to your email.");
                    }
                }

// 2. VISIT COUNT CHECK (For the report requirement)
// We check how many times this specific user_id appears in visitor_log
                String countQuery = "SELECT COUNT(*) FROM visitor_log WHERE user_id = ?";
                PreparedStatement psCount = con.prepareStatement(countQuery);
                psCount.setInt(1, uid);
                var rsCount = psCount.executeQuery();
                if (rsCount.next() && rsCount.getInt(1) >= 5) {
                    session.setAttribute("loyaltyStatus", "Frequent Visitor");
                }

                // 3. Log the visit (Separate try-catch so login works even if logging fails)
                try {
                    String logQuery = "INSERT INTO visitor_log(session_id, user_id, visit_time) VALUES(?,?,NOW())";
                    PreparedStatement psLog = con.prepareStatement(logQuery);
                    psLog.setString(1, session.getId());
                    psLog.setInt(2, uid);
                    psLog.executeUpdate();
                } catch (Exception logEx) {
                    logEx.printStackTrace();
                }

                // 4. Redirect to Dashboard (or Login with success message)
                request.setAttribute("Success", "Logged in successfully!");
                // We use sendRedirect so the URL in the browser changes to /shop
                response.sendRedirect("ProductServlet");
//                request.getRequestDispatcher("Shop.jsp").forward(request, response);

            } else {
                // Failure: Credentials don't match
                request.setAttribute("Error", "Invalid Email or Password");
                request.getRequestDispatcher("Login.jsp").forward(request, response);
            }

        } catch (Exception e) {
            e.printStackTrace();
            request.setAttribute("Error", "Database Error: " + e.getMessage());
            request.getRequestDispatcher("Login.jsp").forward(request, response);
        }
    }

}
