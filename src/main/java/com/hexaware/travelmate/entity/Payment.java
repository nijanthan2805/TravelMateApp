package com.hexaware.travelmate.entity;

import java.time.LocalDateTime;

public class Payment {

    private int paymentID;
    private Booking booking;
    private LocalDateTime paymentDate;
    private Money amount;
    private String paymentMethod;
    private String paymentStatus;

    // Default constructor
    public Payment() {
        this.paymentDate = LocalDateTime.now();
        this.paymentStatus = "pending";
    }

    // Parameterized constructor
    public Payment(int paymentID, Booking booking,
                   LocalDateTime paymentDate, Money amount,
                   String paymentMethod, String paymentStatus) {

        setPaymentID(paymentID);
        setBooking(booking);
        setPaymentDate(paymentDate);
        setAmount(amount);
        setPaymentMethod(paymentMethod);
        setPaymentStatus(paymentStatus);
    }

    // Getters and setters

    public int getPaymentID() {
        return paymentID;
    }

    public void setPaymentID(int paymentID) {
        if (paymentID <= 0) {
            throw new IllegalArgumentException("Invalid payment ID");
        }
        this.paymentID = paymentID;
    }

    public Booking getBooking() {
        return booking;
    }

    public void setBooking(Booking booking) {
        if (booking == null) {
            throw new IllegalArgumentException("Booking is required");
        }
        this.booking = booking;
    }

    public LocalDateTime getPaymentDate() {
        return paymentDate;
    }

    public void setPaymentDate(LocalDateTime paymentDate) {
        if (paymentDate == null) {
            throw new IllegalArgumentException("Payment date is required");
        }
        this.paymentDate = paymentDate;
    }

    public Money getAmount() {
        return amount;
    }

    public void setAmount(Money amount) {
        if (amount == null ||
                amount.getAmount().compareTo(
                        java.math.BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException("Amount must be positive");
        }
        this.amount = amount;
    }

    public String getPaymentMethod() {
        return paymentMethod;
    }

    public void setPaymentMethod(String paymentMethod) {
        this.paymentMethod = paymentMethod;
    }

    public String getPaymentStatus() {
        return paymentStatus;
    }

    public void setPaymentStatus(String paymentStatus) {

        if (paymentStatus == null ||
                !paymentStatus.matches("pending|completed|failed|refunded")) {

            throw new IllegalArgumentException("Invalid payment status");
        }

        this.paymentStatus = paymentStatus;
    }
}
