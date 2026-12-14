package com.hexaware.travelmate.dao;

import com.hexaware.travelmate.entity.Booking;
import com.hexaware.travelmate.entity.Money;

import java.util.List;

public interface IBookingService {

    Booking getBookingById(int bookingId);

    List<Booking> getAllBookings();

    void addBooking(Booking bookingData);

    void updateBooking(Booking bookingData);

    void deleteBooking(int bookingId);

    void confirmBooking(int bookingId);

    void cancelBooking(int bookingId);

    Money calculateRefund(int bookingId);

    Money calculatePackageTotal(int bookingId);


}