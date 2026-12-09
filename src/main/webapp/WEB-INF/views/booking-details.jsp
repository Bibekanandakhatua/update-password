<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Booking Details</title>
</head>
<body>

    <h2>OYO Booking Details</h2>

    <p>Booking ID: ${booking.bookingId}</p>

    <p>Customer Name: ${booking.customerName}</p>

    <p>Hotel Name: ${booking.hotelName}</p>

    <p>Room Type: ${booking.roomType}</p>

    <p>Number Of Days: ${booking.numberOfDays}</p>

    <p>Booking Amount: ${booking.bookingAmount}</p>

</body>
</html>