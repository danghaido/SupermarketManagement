<%@ page language="java" contentType="text/html; charset=UTF-8" %>
<html>
<head>
    <title>Choose Time Period</title>
    <link rel="stylesheet" href="https://cdn.jsdelivr.net/npm/flatpickr/dist/flatpickr.min.css">
    <script src="https://cdn.jsdelivr.net/npm/flatpickr"></script>
    <style>
        body {
            text-align: center;
            background-color: #D8DEE9;
            font-family: 'Segoe UI', sans-serif;
        }

        form {
            display: inline-block;
            margin-top: 40px;
            padding: 25px;
            border-radius: 12px;
            background: #ECEFF4;
            box-shadow: 0 4px 10px rgba(0,0,0,0.1);
        }

        input[type="submit"] {
            margin-top: 15px;
            padding: 8px 20px;
            border: none;
            background: #5E81AC;
            color: white;
            border-radius: 6px;
            cursor: pointer;
        }

        input[type="submit"]:hover {
            background: #4C6788;
        }
    </style>
</head>

<body>
    <h3>Choose Time Period</h3>
    <form action="${pageContext.request.contextPath}/itemStat" method="get">
        <label>Start date:</label>
        <input type="text" id="startDate" name="startDate" required>
        <br><br>
        <label>End date:</label>
        <input type="text" id="endDate" name="endDate" required>
        <br><br>
        <input type="submit" value="Search">
    </form>
    <br>
    <form action="StatSelectionView.jsp">
        <input type="submit" value="Return">
    </form>

    <script>
        flatpickr("#startDate", {
            dateFormat: "Y-m-d",
            altInput: true,
            altFormat: "F j, Y",
            allowInput: false
        });

        flatpickr("#endDate", {
            dateFormat: "Y-m-d",
            altInput: true,
            altFormat: "F j, Y",
            allowInput: false
        });
    </script>
</body>
</html>
