package com.hexaware.travelmate.entity;

public class Hotel implements Bookable {

    private int hotelID;
    private String hotelName;
    private int roomsAvailable;
    private double pricePerNight;

    public Hotel() {
    }

    public Hotel(int hotelID, String hotelName,
                 int roomsAvailable, double pricePerNight) {
        setHotelID(hotelID);
        setHotelName(hotelName);
        setRoomsAvailable(roomsAvailable);
        setPricePerNight(pricePerNight);
    }

    @Override
    public boolean checkAvailability(int quantity) {
        return quantity > 0 && roomsAvailable >= quantity;
    }

    @Override
    public void reserve(int quantity) {
        if (!checkAvailability(quantity)) {
            throw new IllegalArgumentException("Rooms not available");
        }

        roomsAvailable -= quantity;
    }

    @Override
    public void release(int quantity) {
        if (quantity <= 0) {
            throw new IllegalArgumentException("Invalid quantity");
        }

        roomsAvailable += quantity;
    }

    public int getHotelID() {
        return hotelID;
    }

    public void setHotelID(int hotelID) {
        if (hotelID <= 0) {
            throw new IllegalArgumentException("Invalid hotel ID");
        }
        this.hotelID = hotelID;
    }

    public String getHotelName() {
        return hotelName;
    }

    public void setHotelName(String hotelName) {
        if (hotelName == null || hotelName.isBlank()) {
            throw new IllegalArgumentException("Invalid hotel name");
        }
        this.hotelName = hotelName;
    }

    public int getRoomsAvailable() {
        return roomsAvailable;
    }

    public void setRoomsAvailable(int roomsAvailable) {
        if (roomsAvailable < 0) {
            throw new IllegalArgumentException("Rooms cannot be negative");
        }
        this.roomsAvailable = roomsAvailable;
    }

    public double getPricePerNight() {
        return pricePerNight;
    }

    public void setPricePerNight(double pricePerNight) {
        if (pricePerNight <= 0) {
            throw new IllegalArgumentException("Price must be positive");
        }
        this.pricePerNight = pricePerNight;
    }
}
