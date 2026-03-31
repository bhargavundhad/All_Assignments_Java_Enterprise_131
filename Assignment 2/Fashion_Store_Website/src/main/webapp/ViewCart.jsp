<%-- 
    Document   : ViewCart
    Created on : 26-Feb-2026, 11:22:35 am
    Author     : root
--%>

<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<html>
<head>
    <title>Shopping Cart - Fashion Store</title>
    <style>
        table { width: 80%; border-collapse: collapse; margin: 20px auto; }
        th, td { border: 1px solid #ddd; padding: 12px; text-align: center; }
        th { background-color: #333; color: white; }
        .btn-checkout { background-color: green; color: white; padding: 10px 20px; text-decoration: none; border-radius: 5px; }
    </style>
</head>
<body>
    <h2 style="text-align: center;">Your Shopping Cart</h2>
    
    <c:choose>
        <c:when test="${not empty sessionScope.cart}">
            <table>
                <tr>
                    <th>Product ID</th>
                    <th>Quantity</th>
                    <th>Action</th>
                </tr>
                <c:forEach var="entry" items="${sessionScope.cart}">
                <tr>
                    <td>Product #${entry.key}</td>
                    <td>
                        <form action="ManageCartServlet" method="GET" style="display:inline;">
                            <input type="hidden" name="pid" value="${entry.key}">
                            <input type="hidden" name="action" value="update">
                            <input type="number" name="qty" value="${entry.value}" min="1" style="width:50px;">
                            <button type="submit">Update</button>
                        </form>
                    </td>
                    <td>
                        <a href="ManageCartServlet?action=delete&pid=${entry.key}" style="color:red;">Remove</a>
                    </td>
                </tr>
                </c:forEach>
            </table>
            
            <div style="text-align: center; margin-top: 30px;">
                <form action="CheckoutServlet" method="POST">
                    <button type="submit" class="btn-checkout">Confirm Purchase & Generate Bill</button>
                </form>
                <br><br>
                <a href="ProductServlet">Continue Shopping</a>
            </div>
        </c:when>
        <c:otherwise>
            <div style="text-align: center;">
                <h3>Your cart is empty!</h3>
                <a href="ProductServlet">Go to Shop</a>
            </div>
        </c:otherwise>
    </c:choose>
</body>
</html>