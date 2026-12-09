<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>

<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Forgot Password</title>
</head>
<body>

    <h2>Reset Your Password</h2>

    <form action="${pageContext.request.contextPath}/forgot-password"
          method="post">

        Booking ID:
        <input type="number" name="bookingId" required>

        <br><br>

        New Password:
        <input type="password" name="newPassword" required>

        <br><br>

        Confirm Password:
        <input type="password" name="confirmPassword" required>

        <br><br>

        <input type="submit" value="Update Password">

    </form>

    <p style="color:red;">${error}</p>
    <p style="color:green;">${message}</p>

    <a href="${pageContext.request.contextPath}/login">
        Back to Login
    </a>

</body>
</html>
