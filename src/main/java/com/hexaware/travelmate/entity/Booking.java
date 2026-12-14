
package com.hexaware.travelmate.entity;

import java.time.LocalDate;

public abstract class Booking {

    private int bookingID;
    private Customer customer;
    private LocalDate bookingDate;
    private LocalDate travelDate;
    private String bookingType;
    private String status;
    private Money totalAmount;

    public Booking() {
        this.bookingDate = LocalDate.now();
        this.travelDate = LocalDate.now();
        this.bookingType = "PACKAGE";
        this.status = "PENDING";
        this.totalAmount = new Money(
                java.math.BigDecimal.ZERO, "INR"
        );
    }

    public Booking(int bookingID, Customer customer,
                   LocalDate bookingDate, String status,
                   Money totalAmount) {

        setBookingID(bookingID);
        setCustomer(customer);
        setBookingDate(bookingDate);
        setTravelDate(bookingDate);
        setBookingType("PACKAGE");
        setStatus(status);
        setTotalAmount(totalAmount);
    }

    public void confirm() {
        if (!"PENDING".equals(status)) {
            throw new IllegalStateException(
                    "Only pending bookings can be confirmed"
            );
        }

        status = "CONFIRMED";
    }

    public void cancel() {
        if ("COMPLETED".equals(status)) {
            throw new IllegalStateException(
                    "Completed booking cannot be cancelled"
            );
        }

        status = "CANCELLED";
    }

    public abstract Money calculateRefund();

    public int getBookingID() {
        return bookingID;
    }

    public void setBookingID(int bookingID) {
        if (bookingID <= 0) {
            throw new IllegalArgumentException("Invalid booking ID");
        }
        this.bookingID = bookingID;
    }

    public Customer getCustomer() {
        return customer;
    }

    public void setCustomer(Customer customer) {
        if (customer == null) {
            throw new IllegalArgumentException("Customer is required");
        }
        this.customer = customer;
    }

    public LocalDate getBookingDate() {
        return bookingDate;
    }

    public void setBookingDate(LocalDate bookingDate) {
        if (bookingDate == null) {
            throw new IllegalArgumentException("Booking date is required");
        }
        this.bookingDate = bookingDate;
    }

    public LocalDate getTravelDate() {
        return travelDate;
    }

    public void setTravelDate(LocalDate travelDate) {
        if (travelDate == null) {
            throw new IllegalArgumentException("Travel date is required");
        }
        this.travelDate = travelDate;
    }

    public String getBookingType() {
        return bookingType;
    }

    public void setBookingType(String bookingType) {
        if (bookingType == null || bookingType.isBlank()) {
            throw new IllegalArgumentException("Booking type is required");
        }
        this.bookingType = bookingType;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        if (status == null || status.isBlank()) {
            throw new IllegalArgumentException("Invalid status");
        }
        this.status = status;
    }

    public Money getTotalAmount() {
        return totalAmount;
    }

    public void setTotalAmount(Money totalAmount) {
        if (totalAmount == null) {
            throw new IllegalArgumentException("Amount is required");
        }
        this.totalAmount = totalAmount;
    }

    // Display booking details in readable format
    @Override
    public String toString() {
        return "Booking ID: " + bookingID
                + "\nCustomer: " + customer.getFirstName()
                + " " + customer.getLastName()
                + "\nTravel Date: " + travelDate
                + "\nBooking Status: " + status;
    }
}
