package com.hexaware.travelmate.entity;

public interface Bookable {

    boolean checkAvailability(int quantity);

    void reserve(int quantity);

    void release(int quantity);
}
