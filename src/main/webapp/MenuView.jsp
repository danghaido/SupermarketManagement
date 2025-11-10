<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Menu</title>
    <style>
        body {
            font-family: Arial, sans-serif;
            background-color: #D8DEE9;
            text-align: center;
        }

        .container {
            background-color: #E9EDF3;
            border-radius: 12px;
            width: 360px;
            margin: 100px auto;
            padding: 30px;
            box-shadow: 0 2px 8px rgba(0, 0, 0, 0.1);
        }

        h2 {
            color: #111;
            margin-bottom: 20px;
        }

        form {
            margin: 10px 0;
        }

        input[type="submit"] {
            background-color: #5279A6;
            color: white;
            border: none;
            border-radius: 6px;
            padding: 10px 18px;
            font-size: 14px;
            cursor: pointer;
            transition: background-color 0.3s ease;
        }

        input[type="submit"]:hover {
            background-color: #406487;
        }

        p {
            color: green;
        }
    </style>
</head>

<body>
    <div class="container">
        <% 
            String msg = (String) session.getAttribute("registerMsg");
            if (msg != null) {
        %>
            <p><b><%= msg %></b></p>
        <%
                session.removeAttribute("registerMsg");
            }
        %>

        <h2>Welcome to Supermarket System</h2>

        <form action="LoginView.jsp" method="get">
            <input type="submit" name="subLogin" value="Login as an Employee">
        </form>

        <form action="RegisterView.jsp" method="get">
            <input type="submit" name="subRegister" value="Register">
        </form>
    </div>
</body>
</html>
