<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Register Customer</title>
    <style>
        body {
            font-family: Arial, sans-serif;
            background-color: #D8DEE9;
            text-align: center;
        }

        .container {
            background-color: #E9EDF3;
            border-radius: 12px;
            width: 420px;
            margin: 80px auto;
            padding: 30px;
            box-shadow: 0 2px 8px rgba(0, 0, 0, 0.1);
        }

        h2 {
            color: #111;
            margin-bottom: 20px;
        }

        table {
            margin: 0 auto;
        }

        td {
            padding: 8px;
            text-align: left;
        }

        input[type="text"],
        input[type="password"],
        input[type="date"] {
            padding: 6px;
            width: 180px;
            border-radius: 5px;
            border: 1px solid #aaa;
        }

        input[type="submit"] {
            background-color: #5279A6;
            color: white;
            border: none;
            border-radius: 6px;
            padding: 8px 18px;
            font-size: 14px;
            cursor: pointer;
            transition: background-color 0.3s ease;
        }

        input[type="submit"]:hover {
            background-color: #406487;
        }

        a {
            display: block;
            margin-top: 15px;
            text-decoration: none;
            color: #5279A6;
        }

        a:hover {
            text-decoration: underline;
        }

        .error {
            color: red;
            font-weight: bold;
            margin-bottom: 10px;
        }
    </style>
</head>

<body>
    <div class="container">
        <h2>Register New Customer</h2>

        <% 
            String errorMessage = (String) request.getAttribute("errorMessage");
            if (errorMessage != null) {
        %>
            <p class="error"><%= errorMessage %></p>
        <% } %>

        <form action="${pageContext.request.contextPath}/register" method="post">
            <table>
                <tr>
                    <td>Name:</td>
                    <td><input type="text" name="name" required></td>
                </tr>
                <tr>
                    <td>Username:</td>
                    <td><input type="text" name="username" required></td>
                </tr>
                <tr>
                    <td>Password:</td>
                    <td><input type="password" name="password" required></td>
                </tr>
                <tr>
                    <td>Date of Birth:</td>
                    <td><input type="date" name="dob"></td>
                </tr>
                <tr>
                    <td>Address:</td>
                    <td><input type="text" name="address"></td>
                </tr>
                <tr>
                    <td colspan="2" style="text-align:center;">
                        <input type="submit" value="Register">
                    </td>
                </tr>
            </table>
        </form>

        <a href="menuView.jsp">← Back to Menu</a>
    </div>
</body>
</html>
