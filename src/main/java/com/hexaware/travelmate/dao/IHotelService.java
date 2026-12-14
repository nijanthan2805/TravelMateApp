package com.hexaware.travelmate.dao;

import com.hexaware.travelmate.entity.Hotel;
import java.util.List;

public interface IHotelService {

    Hotel getHotelById(int hotelId);

    List<Hotel> getAllHotels();

    void addHotel(Hotel hotelData);

    void updateHotel(Hotel hotelData);

    void deleteHotel(int hotelId);

    boolean checkHotelAvailability(int hotelId, int rooms);

    void reserveHotel(int hotelId, int rooms);

    void releaseHotel(int hotelId, int rooms);
}