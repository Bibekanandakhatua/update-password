<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Booking Success</title>
</head>
<body>

    <h2>Registration Successful!</h2>

    <p>Booking ID: ${OyoResponse.bookingId}</p>

    <p>Customer Name: ${OyoResponse.customerName}</p>

    <a href="${pageContext.request.contextPath}/login">
        Login Now
    </a>

</body>
</html>
