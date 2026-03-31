<%-- 
    Document   : data
    Created on : 22-Jan-2026, 11:43:28 am
    Author     : root
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@taglib prefix="sql" uri="http://java.sun.com/jsp/jstl/sql"%>
<%@taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>JSP Page</title>
    </head>
    <body>
        <!--<h1>Hello World!</h1>-->
        <sql:setDataSource dataSource="jdbc/fStore" />
        
        <sql:query  var="que">
            select * from user_master;
        </sql:query>
                       
            <table border="1">
                <tr>
                    <th>username</th>
                    <th>email</th>
                    <th>address</th>
                    <th>State</th>
                </tr>
                
                <tr>
                    <c:forEach var="row" items="${que.rowsByIndex}" >
                        <td>${row[0]}</td>
                        <td>${row[1]}</td>
                        <td>${row[2]}</td>
                        <td>${row[3]}</td>
                    </c:forEach>
                </tr>
            </table>
    </body>
</html>
