package com.hexaware.travelmate.entity;

public class Tour implements Bookable {

    private int tourID;
    private String tourName;
    private int slotsAvailable;
    private double price;

    public Tour() {
    }

    public Tour(int tourID, String tourName,
                int slotsAvailable, double price) {
        setTourID(tourID);
        setTourName(tourName);
        setSlotsAvailable(slotsAvailable);
        setPrice(price);
    }

    @Override
    public boolean checkAvailability(int quantity) {
        return quantity > 0 && slotsAvailable >= quantity;
    }

    @Override
    public void reserve(int quantity) {
        if (!checkAvailability(quantity)) {
            throw new IllegalArgumentException("Tour slots not available");
        }

        slotsAvailable -= quantity;
    }

    @Override
    public void release(int quantity) {
        if (quantity <= 0) {
            throw new IllegalArgumentException("Invalid quantity");
        }

        slotsAvailable += quantity;
    }

    public int getTourID() {
        return tourID;
    }

    public void setTourID(int tourID) {
        if (tourID <= 0) {
            throw new IllegalArgumentException("Invalid tour ID");
        }
        this.tourID = tourID;
    }

    public String getTourName() {
        return tourName;
    }

    public void setTourName(String tourName) {
        if (tourName == null || tourName.isBlank()) {
            throw new IllegalArgumentException("Invalid tour name");
        }
        this.tourName = tourName;
    }

    public int getSlotsAvailable() {
        return slotsAvailable;
    }

    public void setSlotsAvailable(int slotsAvailable) {
        if (slotsAvailable < 0) {
            throw new IllegalArgumentException("Slots cannot be negative");
        }
        this.slotsAvailable = slotsAvailable;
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
