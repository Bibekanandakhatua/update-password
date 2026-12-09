<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>

<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>OYO Login</title>
</head>
<body>

    <h2>OYO Customer Login</h2>

    <form action="${pageContext.request.contextPath}/login"
          method="post">

        Booking ID:
        <input type="number" name="bookingId" required>

        <br><br>

        Password:
        <input type="password" name="password" required>

        <br><br>

        <input type="submit" value="Login">

    </form>

    <p style="color:red;">${error}</p>

    <p style="color:green;">${message}</p>

    <br>

    <a href="${pageContext.request.contextPath}/forgot-password">
        Forgot Password?
    </a>

</body>
</html>
