<%-- 
    Document   : admin
    Created on : 25-Feb-2026, 9:52:38 am
    Author     : root
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>JSP Page</title>
    </head>
    <body>
        <h3>Admin - Add New Product</h3>
        <form action="AdminServlet" method="POST">
            <input type="text" name="pname" placeholder="Product Name" required>
            <input type="number" step="0.01" name="price" placeholder="Price" required>
            <input type="text" name="unit" placeholder="Unit (e.g. Pcs)" required>
            <input type="number" step="0.1" name="discount" placeholder="Discount %">
            <input type="text" name="image" placeholder="Image Filename (e.g. p1.jpg)">
            <input type="number" name="cat_id" placeholder="Category ID" required>
            <input type="number" name="stock" placeholder="Stock Quantity" required>
            <button type="submit">Add Product</button>
        </form>

        <hr>
        <h3>Manage Existing Products</h3>
        <table border="1">
            <tr><th>ID</th><th>Name</th><th>Price</th><th>Stock</th><th>Action</th></tr>
            <c:forEach var="item" items="${adminProducts}"> <tr>
                    <td>${item.id}</td>
                    <td>${item.name}</td>
                    <td>${item.price}</td>
                    <td>${item.stock}</td>
                    <td><a href="AdminServlet?action=delete&id=${item.id}">Delete</a></td>
                </tr>
            </c:forEach>
        </table>
    </body>
</html>
