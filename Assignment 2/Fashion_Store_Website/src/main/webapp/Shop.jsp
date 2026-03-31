<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<html>
    <head>
        <title>Fashion Store - Shop</title>
        <style>
            .product-grid {
                display: flex;
                gap: 20px;
                flex-wrap: wrap;
                margin-bottom: 30px;
            }
            .card {
                border: 1px solid #ccc;
                padding: 15px;
                width: 200px;
                text-align: center;
                border-radius: 8px;
            }
            .card img {
                max-width: 100%;
                height: 150px;
                object-fit: cover;
            }
            .cart-section {
                background: #f9f9f9;
                padding: 20px;
                border-top: 2px solid #333;
            }
            table {
                width: 100%;
                border-collapse: collapse;
                margin-bottom: 15px;
            }
            th, td {
                border: 1px solid #ddd;
                padding: 8px;
                text-align: left;
            }
            th {
                background-color: #eee;
            }
        </style>
    </head>
    <body>
        <div style="text-align: right; padding: 10px; background-color: #f4f4f4;">
            <span>Welcome, <strong>${username}</strong>!</span> | 
            <a href="logout" style="color: red; font-weight: bold; text-decoration: none;">Logout</a>
        </div>

        <div class="product-grid">
            <c:forEach var="p" items="${products}">
                <div class="card">
                    <img src="images/${p.image}" alt="${p.name}">
                    <h3>${p.name}</h3>
                    <p>Price: $${p.price}</p>
                    <form action="AddToCartServlet" method="POST">
                        <input type="hidden" name="pid" value="${p.id}">
                        <button type="submit">Add to Cart</button>
                    </form>
                </div>
            </c:forEach>
        </div>

        <div class="cart-section">
            <h3>? Your Shopping Cart</h3>
            <c:choose>
                <c:when test="${not empty sessionScope.cart}">
                    <table>
                        <tr>
                            <th>Product ID</th>
                            <th>Quantity</th>
                            <th>Action</th>
                        </tr>
                        <c:forEach var="item" items="${sessionScope.cart}">
                            <tr>
                                <td>Product #${item.key}</td>
                                <td>${item.value}</td>
                                <td>
                                    <a href="ManageCartServlet?action=delete&pid=${item.key}" style="color:red;">Remove</a>
                                </td>
                            </tr>
                        </c:forEach>
                    </table>

                    <form action="CheckoutServlet" method="POST">
                        <button type="submit" style="background-color: green; color: white; padding: 10px; cursor: pointer;">
                            Confirm Purchase & Generate Bill
                        </button>
                    </form>
                </c:when>
                <c:otherwise>
                    <p>Your cart is empty. Add some fashion items!</p>
                </c:otherwise>
            </c:choose>
        </div>
    </body>
</html>