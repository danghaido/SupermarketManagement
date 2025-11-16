<%@ page import="java.util.*, model.Transaction" %>
<%@ page contentType="text/html; charset=UTF-8" %>
<html>
<head>
    <title>Transaction List</title>
    <style>
        body { text-align:center; background-color:#D8DEE9; font-family:Arial, sans-serif; }
        table { border-collapse:collapse; margin:20px auto; width:70%; background-color:#F4F7FB;
                border-radius:10px; box-shadow:0 0 10px rgba(0,0,0,0.2); }
        th, td { border:1px solid #ccc; padding:10px 15px; text-align:center; }
        th { background-color:#4C566A; color:white; font-weight:bold; }
        tr:nth-child(even) { background-color:#E5E9F0; }
        input[type="submit"] { background-color:#4C566A; color:white; border:none;
                               padding:8px 15px; border-radius:5px; cursor:pointer; }
    </style>
</head>
<body>
    <h3>Transactions for <%= request.getAttribute("itemName") %></h3>
    <p><%= request.getAttribute("startDate") %> - <%= request.getAttribute("endDate") %></p>

    <%
    	@SuppressWarnings("unchecked")
        List<Transaction> list = (List<Transaction>) request.getAttribute("transactions");
    %>

    <table>
        <tr>
            <th>ID</th>
            <th>Payment Date</th>
            <th>Payment Type</th>
            <th>Customer Name</th>
            <th>Quantity</th>
            <th>Total Money</th>
        </tr>
        <%
            if (list != null && !list.isEmpty()) {
                for (Transaction t : list) {
        %>
        <tr>
            <td><%= t.getId() %></td>
            <td><%= t.getPaymentDate() %></td>
            <td><%= t.getPaymentType() %></td>
            <td><%= t.getCustomerName() %></td>
            <td><%= t.getQuantity() %></td>
            <td><%= t.getTotalPayment() %></td>
        </tr>
        <%
                }
            } else {
        %>
        <tr><td colspan="5">No transaction found.</td></tr>
        <%
            }
        %>
    </table>

    <form action="${pageContext.request.contextPath}/itemStat" method="get">
        <input type="hidden" name="startDate" value="<%= request.getAttribute("startDate") %>">
        <input type="hidden" name="endDate" value="<%= request.getAttribute("endDate") %>">
        <input type="submit" value="Return" />
    </form>
</body>
</html>
