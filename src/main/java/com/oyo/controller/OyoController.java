package com.oyo.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.ModelAndView;

import jakarta.servlet.http.HttpSession;

import com.oyo.entity.OyoEntity;
import com.oyo.request.OyoRequest;
import com.oyo.response.OyoResponse;
import com.oyo.service.OyoService;

@Controller
public class OyoController {

    @Autowired
    OyoService oyoService;

    // Open registration page
    @GetMapping("/oyo-registration")
    public ModelAndView openRegistration() {
        return new ModelAndView("registration");
    }

    // Save booking and generate Booking ID
    @PostMapping("/registration")
    public ModelAndView checkBooking(
            @ModelAttribute OyoRequest oyoRequest) {

        ModelAndView mav = new ModelAndView();

        OyoResponse oyoResponse =
                oyoService.doBooking(oyoRequest, "CUSTOMER");

        mav.setViewName("oyo-registration");
        mav.addObject("OyoResponse", oyoResponse);

        return mav;
    }

    // Open login page
    @GetMapping("/login")
    public ModelAndView openLogin() {
        return new ModelAndView("login");
    }

    // Verify login
    @PostMapping("/login")
    public ModelAndView checkLogin(
            @RequestParam("bookingId") int bookingId,
            @RequestParam("password") String password,
            HttpSession session) {

        ModelAndView mav = new ModelAndView();

        boolean valid =
                oyoService.validateLogin(bookingId, password);

        if (valid) {

            OyoEntity entity =
                    oyoService.getBookingById(bookingId);

            session.setAttribute(
                    "loggedInUsername",
                    entity.getCustomerName());

            mav.setViewName("booking-details");
            mav.addObject("booking", entity);

        } else {

            mav.setViewName("login");
            mav.addObject("error",
                    "Invalid Booking ID or Password.");
        }

        return mav;
    }

    // Open Forgot Password page
    @GetMapping("/forgot-password")
    public ModelAndView openForgotPassword() {
        return new ModelAndView("forgot-password");
    }

    // Reset Password
    @PostMapping("/forgot-password")
    public ModelAndView resetPassword(
            @RequestParam("bookingId") int bookingId,
            @RequestParam("newPassword") String newPassword,
            @RequestParam("confirmPassword") String confirmPassword) {

        ModelAndView mav = new ModelAndView();

        // Check password confirmation
        if (!newPassword.equals(confirmPassword)) {

            mav.setViewName("forgot-password");
            mav.addObject("error", "Passwords do not match.");

            return mav;
        }

        // Update password in database
        boolean updated =
                oyoService.updatePassword(bookingId, newPassword);

        if (updated) {

            mav.setViewName("login");
            mav.addObject("message",
                    "Password updated successfully. Please login.");

        } else {

            mav.setViewName("forgot-password");
            mav.addObject("error",
                    "Booking ID not found.");
        }

        return mav;
    }
}
