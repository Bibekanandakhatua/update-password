<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>OYO Booking</title>
</head>
<body>

<h2>OYO Room Booking</h2>

<form action="registration" method="post">

    Customer Name:
    <input type="text" name="customerName">
    <br><br>

    Hotel Name:
    <input type="text" name="hotelName">
    <br><br>

    Room Type:
    <input type="text" name="roomType">
    <br><br>

    Booking Amount:
    <input type="number" name="bookingAmount">
    <br><br>

    Number Of Days:
    <input type="number" name="numberOfDays">
    <br><br>
    Password :
    <input type="text" name="password">
    <br><br>

    <input type="submit" value="registration">

</form>

</body>
</html>
