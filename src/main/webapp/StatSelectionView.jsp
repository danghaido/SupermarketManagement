<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Select Statistic Type</title>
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

        h3 {
            color: #111;
            margin-bottom: 20px;
        }

        form {
            margin: 12px 0;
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

        .message {
            color: red;
            font-weight: bold;
            margin-top: 15px;
        }
    </style>
</head>
<body>
    <div class="container">
        <h3>Select Statistic Type</h3>

        <!-- View by revenue -->
        <form action="StatSelectionView.jsp" method="get">
            <input type="hidden" name="type" value="revenue" />
            <input type="submit" value="View by Revenue" />
        </form>

        <!-- View by number -->
        <form action="StatSelectionView.jsp" method="get">
            <input type="hidden" name="type" value="number" />
            <input type="submit" value="View by Number" />
        </form>

        <!-- Return -->
        <form action="MenuViewStat.jsp">
            <input type="submit" value="Return" />
        </form>

        <% 
            String type = request.getParameter("type");
            if ("number".equals(type)) { 
        %>
            <p class="message">Feature not updated yet!</p>
        <% 
            } else if ("revenue".equals(type)) { 
                response.sendRedirect("TimePeriodView.jsp?type=revenue");
            } 
        %>
    </div>
</body>
</html>
