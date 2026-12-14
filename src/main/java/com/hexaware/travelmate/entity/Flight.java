
package com.hexaware.travelmate.entity;

public class Flight implements Bookable {

    private int flightID;
    private String flightNumber;
    private String destination;
    private int seatsAvailable;
    private double price;

    public Flight() {
    }

    public Flight(int flightID, String flightNumber,
                  int seatsAvailable, double price) {
        setFlightID(flightID);
        setFlightNumber(flightNumber);
        setSeatsAvailable(seatsAvailable);
        setPrice(price);
    }

    public Flight(int flightID, String flightNumber,
                  String destination, int seatsAvailable,
                  double price) {

        this(flightID, flightNumber, seatsAvailable, price);
        setDestination(destination);
    }

    @Override
    public boolean checkAvailability(int quantity) {
        return quantity > 0 && seatsAvailable >= quantity;
    }

    @Override
    public void reserve(int quantity) {
        if (!checkAvailability(quantity)) {
            throw new IllegalArgumentException("Seats not available");
        }

        seatsAvailable -= quantity;
    }

    @Override
    public void release(int quantity) {
        if (quantity <= 0) {
            throw new IllegalArgumentException("Invalid quantity");
        }

        seatsAvailable += quantity;
    }

    public int getFlightID() {
        return flightID;
    }

    public void setFlightID(int flightID) {
        if (flightID <= 0) {
            throw new IllegalArgumentException("Invalid flight ID");
        }
        this.flightID = flightID;
    }

    public String getFlightNumber() {
        return flightNumber;
    }

    public void setFlightNumber(String flightNumber) {
        if (flightNumber == null || flightNumber.isBlank()) {
            throw new IllegalArgumentException("Invalid flight number");
        }
        this.flightNumber = flightNumber;
    }

    public String getDestination() {
        return destination;
    }

    public void setDestination(String destination) {
        if (destination == null || destination.isBlank()) {
            throw new IllegalArgumentException("Invalid destination");
        }
        this.destination = destination;
    }

    public int getSeatsAvailable() {
        return seatsAvailable;
    }

    public void setSeatsAvailable(int seatsAvailable) {
        if (seatsAvailable < 0) {
            throw new IllegalArgumentException("Seats cannot be negative");
        }
        this.seatsAvailable = seatsAvailable;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        if (price <= 0) {
            throw new IllegalArgumentException("Price must be positive");
        }
        this.price = price;
    }
}
