
package com.hexaware.travelmate.dao;

import com.hexaware.travelmate.entity.Tour;
import java.util.List;

public interface ITourService {

    Tour getTourById(int tourId);

    List<Tour> getAllTours();

    void addTour(Tour tourData);

    void updateTour(Tour tourData);

    void deleteTour(int tourId);

    boolean checkTourAvailability(int tourId, int slots);

    void reserveTour(int tourId, int slots);

    void releaseTour(int tourId, int slots);
}
