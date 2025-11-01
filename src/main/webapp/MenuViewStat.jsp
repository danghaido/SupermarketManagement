<%@ page language="java" contentType="text/html; charset=UTF-8" %>
<html>
<head>
    <title>Menu - View Statistic</title>
    <style>
        body {
            font-family: Arial, sans-serif;
            background-color: #D8DEE9;
            text-align: center;
        }

        .container {
            background-color: #E9EDF3;
            border-radius: 12px;
            width: 320px;
            margin: 80px auto;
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
            padding: 8px 18px;
            font-size: 14px;
            cursor: pointer;
            transition: background-color 0.3s ease;
        }

        input[type="submit"]:hover {
            background-color: #406487;
        }
    </style>
</head>
<body>
    <div class="container">
        <h2>Management Menu</h2>

        <form action="StatSelectionView.jsp" method="get">
            <input type="submit" value="View stat" />
        </form>

        <form action="logout" method="get">
            <input type="submit" value="Log out" />
        </form>
    </div>
</body>
</html>
