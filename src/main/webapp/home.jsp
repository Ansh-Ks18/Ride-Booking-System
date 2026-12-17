<%@ page language="java"
    contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>

<%
    
Integer customerId =
(Integer) session.getAttribute("customerId");

    String customerName =
        (String) session.getAttribute("customerName");

    String customerEmail =
        (String) session.getAttribute("customerEmail");

 
%>

<!DOCTYPE html>
<html>

<head>

    <meta charset="UTF-8">

    <title>Customer Home</title>

</head>

<body>

    <h1>Welcome, <%= customerName %>!</h1>

    <p>
        Customer ID:
        <%= customerId %>
    </p>

    <p>
        Email:
        <%= customerEmail %>
    </p>

    <br>

    <a href="logout">
        <button>Logout</button>
    </a>

</body>

</html>