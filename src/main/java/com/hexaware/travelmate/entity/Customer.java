package com.hexaware.travelmate.entity;

import java.util.ArrayList;
import java.util.List;

public class Customer {

    private int customerID;
    private String firstName;
    private String lastName;
    private String passportNumber;
    private List<Booking> itinerary;

    public Customer() {
        itinerary = new ArrayList<>();
    }

    public Customer(int customerID, String firstName,
                    String lastName, String passportNumber) {

        setCustomerID(customerID);
        setFirstName(firstName);
        setLastName(lastName);
        setPassportNumber(passportNumber);
        itinerary = new ArrayList<>();
    }

    public void addBooking(Booking booking) {
        if (booking == null) {
            throw new IllegalArgumentException("Booking cannot be null");
        }

        itinerary.add(booking);
    }

    public String getFullItinerary() {
        StringBuilder result = new StringBuilder();

        for (Booking booking : itinerary) {
            result.append("Booking ID: ")
                    .append(booking.getBookingID())
                    .append(", Status: ")
                    .append(booking.getStatus())
                    .append("\n");
        }

        return result.toString();
    }

    public int getCustomerID() {
        return customerID;
    }

    public void setCustomerID(int customerID) {
        if (customerID <= 0) {
            throw new IllegalArgumentException("Invalid customer ID");
        }
        this.customerID = customerID;
    }

    public String getFirstName() {
        return firstName;
    }

    public void setFirstName(String firstName) {
        if (firstName == null || firstName.isBlank()) {
            throw new IllegalArgumentException("Invalid first name");
        }
        this.firstName = firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public void setLastName(String lastName) {
        if (lastName == null || lastName.isBlank()) {
            throw new IllegalArgumentException("Invalid last name");
        }
        this.lastName = lastName;
    }

    public String getPassportNumber() {
        return passportNumber;
    }

    public void setPassportNumber(String passportNumber) {
        this.passportNumber = passportNumber;
    }

    public List<Booking> getItinerary() {
        return new ArrayList<>(itinerary);
    }

    public void setItinerary(List<Booking> itinerary) {
        if (itinerary == null) {
            throw new IllegalArgumentException("Itinerary cannot be null");
        }
        this.itinerary = new ArrayList<>(itinerary);
    }
}
