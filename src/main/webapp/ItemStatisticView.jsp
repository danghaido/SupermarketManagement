<%@ page import="java.util.*, model.ItemStat" %>
<%@ page contentType="text/html; charset=UTF-8" %>
<html>
<head>
    <title>Item Statistic</title>
    <style>
        body {
            text-align: center;
            background-color: #D8DEE9;
            font-family: Arial, sans-serif;
        }

        table {
            border-collapse: collapse;
            margin: 20px auto;
            width: 70%;
            background-color: #F4F7FB;
            border-radius: 10px;
            overflow: hidden;
            box-shadow: 0 0 10px rgba(0,0,0,0.2);
        }

        th, td {
            border: 1px solid #ccc;
            padding: 10px 15px;
            text-align: center;
        }

        th {
            background-color: #4C566A;
            color: white;
            font-weight: bold;
        }

        tr:nth-child(even) {
            background-color: #E5E9F0;
        }

        tr:hover {
            background-color: #D8DEE9;
            cursor: pointer;
        }

        input[type="submit"] {
            background-color: #4C566A;
            color: white;
            border: none;
            padding: 8px 15px;
            border-radius: 5px;
            cursor: pointer;
        }

        input[type="submit"]:hover {
            background-color: #3B4252;
        }
    </style>
</head>

<body>
    <h3>
        From <%= request.getParameter("startDate") %> to 
        <%= request.getParameter("endDate") %>
    </h3>

    <%
    	@SuppressWarnings("unchecked")
        List<ItemStat> list = (List<ItemStat>) request.getAttribute("stats");
    %>

    <table>
        <tr>
            <th>ID</th>
            <th>Name</th>
            <th>Total Sale Quantity</th>
            <th>Total Revenue</th>
        </tr>
        <%
            if (list != null && !list.isEmpty()) {
                for (ItemStat item : list) {
        %>
        <tr onclick="location.href='${pageContext.request.contextPath}/transactionList?id=<%=item.getId()%>&name=<%=item.getName()%>&startDate=<%=request.getAttribute("startDate")%>&endDate=<%=request.getAttribute("endDate")%>'">
            <td><%= item.getId() %></td>
            <td><%= item.getName() %></td>
            <td><%= item.getTotalSaleQuantity() %></td>
            <td><%= item.getTotalRevenue() %></td>
        </tr>
        <%
                }
            } else {
        %>
        <tr><td colspan="4">No data found.</td></tr>
        <%
            }
        %>
    </table>

    <br>
    <form action="TimePeriodView.jsp">
        <input type="submit" value="Return" />
    </form>
</body>
</html>
