<%@ page language="java" contentType="text/html; charset=UTF-8" %>
<html>
<head>
    <title>Updating...</title>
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
            margin-bottom: 15px;
        }

        p {
            color: #333;
            margin-bottom: 25px;
        }

        form {
            margin-top: 10px;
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
        <h2>Feature under development</h2>
        <p>Xin lỗi, chức năng này hiện chưa mở cho vai trò của bạn.</p>

        <form action="logout" method="get">
            <input type="submit" value="Log out" />
        </form>
    </div>
</body>
</html>
