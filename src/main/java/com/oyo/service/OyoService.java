package com.oyo.service;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import com.oyo.entity.OyoEntity;
import com.oyo.repository.OyoRepository;
import com.oyo.request.OyoRequest;
import com.oyo.response.OyoResponse;

@Service
public class OyoService {

    @Autowired
    OyoRepository oyoRepository;

    private final BCryptPasswordEncoder passwordEncoder =
            new BCryptPasswordEncoder();

    // Registration
    public OyoResponse doBooking(OyoRequest oyoRequest, String username) {

        OyoEntity entity = new OyoEntity();

        entity.setBookingAmount(oyoRequest.getBookingAmount());
        entity.setCustomerName(oyoRequest.getCustomerName());
        entity.setHotelName(oyoRequest.getHotelName());
        entity.setRoomType(oyoRequest.getRoomType());
        entity.setNumberOfDays(oyoRequest.getNumberOfDays());

        // Encode password
        entity.setPassword(
                passwordEncoder.encode(oyoRequest.getPassword()));

        entity.setAuditUser(username);

        OyoEntity oyoEntity = oyoRepository.save(entity);

        OyoResponse response = new OyoResponse();

        response.setBookingAmount(oyoEntity.getBookingAmount());
        response.setCustomerName(oyoEntity.getCustomerName());
        response.setHotelName(oyoEntity.getHotelName());
        response.setNumberOfDays(oyoEntity.getNumberOfDays());
        response.setRoomType(oyoEntity.getRoomType());
        response.setBookingId(oyoEntity.getBookingId());

        return response;
    }

    // Login validation
    public boolean validateLogin(int bookingId, String password) {

        Optional<OyoEntity> optional =
                oyoRepository.findById(bookingId);

        if (optional.isPresent()) {

            OyoEntity entity = optional.get();

            return passwordEncoder.matches(
                    password, entity.getPassword());
        }

        return false;
    }

    // Retrieve booking by ID
    public OyoEntity getBookingById(int bookingId) {

        return oyoRepository.findById(bookingId)
                .orElse(null);
    }

    // Forgot Password - Update Password
    public boolean updatePassword(int bookingId, String newPassword) {

        Optional<OyoEntity> optional =
                oyoRepository.findById(bookingId);

        if (optional.isPresent()) {

            OyoEntity entity = optional.get();

            // Encode the new password
            entity.setPassword(
                    passwordEncoder.encode(newPassword));

            // Update database
            oyoRepository.save(entity);

            return true;
        }

        return false;
    }
}
