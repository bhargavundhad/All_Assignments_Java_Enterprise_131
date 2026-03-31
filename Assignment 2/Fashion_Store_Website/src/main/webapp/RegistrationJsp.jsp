<%-- 
    Document   : RegistrationJsp
    Created on : 27-Jan-2026, 11:46:14 am
    Author     : root
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@page  import="java.util.UUID"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>

<%

    String captcha = UUID.randomUUID().toString().substring(0, 6);
    session.setAttribute("captcha_key", captcha);

%>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>JSP Page</title>
    </head>
    <body>



        <c:if test="${not empty errors}">
            <div style="color: white; background-color: #d9534f; padding: 10px; border-radius: 5px; margin-bottom: 20px;">
                <ul style="margin: 0;">
                    <c:forEach var="err" items="${errors}">
                        <li>${err}</li>
                    </c:forEach>
                </ul>
            </div>
        </c:if>

        <c:if test="${not empty successMsg}">
            <div style="color: white; background-color: #5cb85c; padding: 10px; border-radius: 5px; margin-bottom: 20px;">
                ${successMsg}
            </div>
        </c:if>
        
        <form action="regServlet" method="post">    
            <div class="form-section">
                <h3>Account Details</h3>
                <label>Login ID (Unique):</label>
                <input type="text" name="login_id" value="${v_log_id}" required><br><br>

                <label>Password:</label>
                <input type="password" name="password"  required><br><br>

                <label>Security Question:</label>
                <input type="text" name="password_question" required><br><br>

                <label>Security Answer:</label>
                <input type="text" name="password_answer"  required>
            </div>

            <div class="form-section">
                <h3>Personal Information</h3>
                <label>Full Name:</label>
                <input type="text" name="username" value="${v_uname}" required><br><br>

                <label>Email:</label>
                <input type="email" name="email" value="${v_email}" required><br><br>

                <label>Phone:</label>
                <input type="tel" name="phone" value="${v_phone}"><br><br>

                <label>Date of Birth:</label>
                <input type="date" name="DOB" value="${v_dob}" required>
            </div>

            <div class="form-section">
                <h3>Shipping Address</h3>
                <label>Street Address:</label>
                <textarea name="address" value="${v_addr}"></textarea><br><br>

                <label>City:</label>
                <input type="text" name="city" value="${v_city}">

                <label>State:</label>
                <input type="text" name="state" value="${v_state}">

                <label>Country:</label>
                <input type="text" name="country" value="${v_country}"><br><br>

                <label>Pin Code:</label>
                <input type="text" name="pin" value="${v_pin}"><br><br>
            </div>

            <div class="form-section">
                <span class="captcha-box"><%= captcha%></span><br>
                <label>Verify you are human:</label>

                <input type="text" name="user_captcha" placeholder="Enter code above"  required><br><br>
            </div>

            <input type="submit" value="Register Now">
        </form>

    </body>
</html>
