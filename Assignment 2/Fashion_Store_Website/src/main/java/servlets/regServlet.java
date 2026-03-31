package servlets;

import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet(name = "regServlet", urlPatterns = {"/regServlet"})
public class regServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        // 1. Capture all form parameters
        String log_id = request.getParameter("login_id");
        String password = request.getParameter("password");
        String pass_que = request.getParameter("password_question");
        String pass_ans = request.getParameter("password_answer");
        String uname = request.getParameter("username");
        String email = request.getParameter("email");
        String phone = request.getParameter("phone");
        String dob = request.getParameter("DOB");
        String addr = request.getParameter("address");
        String city = request.getParameter("city");
        String state = request.getParameter("state");
        String country = request.getParameter("country");
        String pin = request.getParameter("pin");
        String user_captcha = request.getParameter("user_captcha");

        // 2. Create a list to store multiple error messages
        List<String> errorList = new ArrayList<>();

        try (Connection conn = DBConnection.getConnection()) {
            
            // --- VALIDATION 1: Check Captcha ---
            Object sessObj = request.getSession().getAttribute("captcha_key");
            String sessString = (sessObj != null) ? sessObj.toString() : "";
            
            if (user_captcha == null || !user_captcha.equalsIgnoreCase(sessString)) {
                errorList.add("Invalid Captcha code. Please try again.");
            }

            // --- VALIDATION 2: Check if Login ID exists ---
            String checkSql = "SELECT login_id FROM user_master WHERE login_id = ?";
            try (PreparedStatement psId = conn.prepareStatement(checkSql)) {
                psId.setString(1, log_id);
                try (ResultSet rs = psId.executeQuery()) {
                    if (rs.next()) {
                        errorList.add("Login ID '" + log_id + "' is already taken.");
                    }
                }
            }

            // --- DECISION POINT ---
            if (!errorList.isEmpty()) {
                // If there are any errors, send the list and the typed data back
                request.setAttribute("errors", errorList);
                preserveFormData(request); // Helper method defined below
                request.getRequestDispatcher("RegistrationJsp.jsp").forward(request, response);
                return;
            }

            // --- DATABASE INSERT (Only if no errors) ---
            String sql = "INSERT INTO user_master (username, login_id, password, password_question, password_answer, email, phone, address, city, DOB, State, country, pin) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";
            
            try (PreparedStatement ps = conn.prepareStatement(sql)) {
                ps.setString(1, uname);
                ps.setString(2, log_id);
                ps.setString(3, password);
                ps.setString(4, pass_que);
                ps.setString(5, pass_ans);
                ps.setString(6, email);
                ps.setString(7, phone);
                ps.setString(8, addr);
                ps.setString(9, city);
                ps.setString(10, dob);
                ps.setString(11, state);
                ps.setString(12, country);
                ps.setString(13, pin);

                int row = ps.executeUpdate();
                if (row > 0) {
                    request.setAttribute("successMsg", "Registration Successful! Please login.");
                    request.getRequestDispatcher("Login.jsp").forward(request, response);
                }
            }

        } catch (Exception e) {
            e.printStackTrace();
            errorList.add("Database Error: " + e.getMessage());
            request.setAttribute("errors", errorList);
            request.getRequestDispatcher("RegistrationJsp.jsp").forward(request, response);
        }
    }

    // Helper method to keep the code clean
    private void preserveFormData(HttpServletRequest request) {
        request.setAttribute("v_log_id", request.getParameter("login_id"));
        request.setAttribute("v_uname", request.getParameter("username"));
        request.setAttribute("v_email", request.getParameter("email"));
        request.setAttribute("v_phone", request.getParameter("phone"));
        request.setAttribute("v_addr", request.getParameter("address"));
        request.setAttribute("v_city", request.getParameter("city"));
        request.setAttribute("v_dob", request.getParameter("DOB"));
        request.setAttribute("v_state", request.getParameter("state"));
        request.setAttribute("v_country", request.getParameter("country"));
        request.setAttribute("v_pin", request.getParameter("pin"));
    }
}