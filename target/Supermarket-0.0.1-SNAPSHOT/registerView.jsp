<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Register Customer</title>
</head>
<body>
    <h2>Register New Customer</h2>
    <form action="register" method="post">
        <table>
            <tr>
                <td>Name:</td>
                <td><input type="text" name="inoutName" required></td>
            </tr>
            <tr>
                <td>Username:</td>
                <td><input type="text" name="inoutUsername" required></td>
            </tr>
            <tr>
                <td>Password:</td>
                <td><input type="password" name="inoutPassword" required></td>
            </tr>
            <tr>
                <td>Date of Birth:</td>
                <td><input type="date" name="inoutDob"></td>
            </tr>
            <tr>
                <td>Card Number:</td>
                <td><input type="text" name="inoutCardnumber"></td>
            </tr>
            <tr>
                <td colspan="2" style="text-align:center;">
                    <input type="submit" name="subRegister" value="Register">
                </td>
            </tr>
        </table>
    </form>
    <a href="menuView.jsp">Back to Menu</a>
</body>
</html>