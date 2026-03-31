<%-- 
    Document   : OrderSuccess
    Created on : 25-Feb-2026, 9:48:27 am
    Author     : root
--%>

<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <title>Order Confirmed - Fashion Store</title>
    <style>
        .invoice-box {
            max-width: 600px; margin: auto; padding: 30px;
            border: 1px solid #eee; box-shadow: 0 0 10px rgba(0, 0, 0, .15);
            font-family: 'Helvetica', 'Arial', sans-serif;
        }
        .success-header { color: green; text-align: center; }
    </style>
</head>
<body>
    <div class="invoice-box">
        <h1 class="success-header">Order Successful!</h1>
        <hr>
        <p><strong>Status:</strong> ${message}</p>
        <p><strong>Payment Mode:</strong> Cash on Delivery (Success)</p>
        <hr>
        <h3>Thank you for shopping with us, ${username}!</h3>
        <p>Your items will be delivered within 3-5 business days.</p>
        
        <div style="text-align: center; margin-top: 20px;">
            <a href="ProductServlet" style="padding: 10px; background: #333; color: #fff; text-decoration: none;">Back to Shop</a>
            <button onclick="window.print()">Print Bill</button>
        </div>
    </div>
</body>
</html>
