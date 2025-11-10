<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Login Page</title>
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

        table {
            margin: 0 auto;
        }

        td {
            padding: 8px;
        }

        input[type="text"],
        input[type="password"] {
            padding: 6px;
            width: 160px;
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

        .error {
            color: red;
            margin-top: 10px;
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
    </style>
</head>

<body>
    <div class="container">
        <h2>Employee Login</h2>

        <form action="${pageContext.request.contextPath}/login" method="post">
            <table>
                <tr>
                    <td>Username:</td>
                    <td><input type="text" name="username" required></td>
                </tr>
                <tr>
                    <td>Password:</td>
                    <td><input type="password" name="password" required></td>
                </tr>
                <tr>
                    <td colspan="2" style="text-align:center;">
                        <input type="submit" value="Login">
                    </td>
                </tr>
            </table>
        </form>

        <% if (request.getAttribute("errorMessage") != null) { %>
            <p class="error"><%= request.getAttribute("errorMessage") %></p>
        <% } %>

        <a href="MenuView.jsp">← Back to Menu</a>
    </div>
</body>
</html>
