<%-- 
    Document   : Login
    Created on : 03-Feb-2026, 11:19:28 am
    Author     : root
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>JSP Page</title>
    </head>
    <body>
        <c:if test="${not empty Success}">
            <div style="color:green;">
                ${Success}
            </div>
        </c:if>

        <% if (request.getAttribute("Error") != null) {%>
        <div style="color:red;"><%= request.getAttribute("Error")%>
        </div>
        <% }%>

        <h1>Login Page</h1>

        <form action="loginServlet" method="post">
            <label>Email</label>
            <input type="text" name="email" required /> <br><br>

            <label>Password</label>
            <input type="text" name="password" required /> <br><br>

            <input type="submit" name="login" value="Login" />
        </form>
    </body>
</html>
