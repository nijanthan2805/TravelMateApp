package com.hexaware.travelmate.entity;

import java.time.LocalDate;
import java.math.BigDecimal;

public class PackageBooking extends Booking {

    private Flight flight;
    private Hotel hotel;
    private Tour tour;

    private static final BigDecimal BUNDLE_DISCOUNT =
            new BigDecimal("0.10");

    public PackageBooking() {
        super();
    }

    public PackageBooking(int bookingID, Customer customer,
                          LocalDate bookingDate, String status,
                          Flight flight, Hotel hotel, Tour tour) {

        super(bookingID, customer, bookingDate, status,
                new Money(BigDecimal.ZERO, "INR"));

        this.flight = flight;
        this.hotel = hotel;
        this.tour = tour;

        setTotalAmount(calculateTotal());
    }

    public Money calculateTotal() {

        int serviceCount = 0;
        BigDecimal total = BigDecimal.ZERO;

        if (flight != null) {
            total = total.add(BigDecimal.valueOf(flight.getPrice()));
            serviceCount++;
        }

        if (hotel != null) {
            total = total.add(BigDecimal.valueOf(hotel.getPricePerNight()));
            serviceCount++;
        }

        if (tour != null) {
            total = total.add(BigDecimal.valueOf(tour.getPrice()));
            serviceCount++;
        }

        // Apply 10% discount when at least two services are selected
        if (serviceCount >= 2) {
            BigDecimal discount = total.multiply(BUNDLE_DISCOUNT);
            total = total.subtract(discount);
        }

        return new Money(total, "INR");
    }

    @Override
    public Money calculateRefund() {

        if ("CANCELLED".equals(getStatus())) {
            return getTotalAmount();
        }

        return new Money(BigDecimal.ZERO, "INR");
    }

    public Flight getFlight() {
        return flight;
    }

    public void setFlight(Flight flight) {
        this.flight = flight;
    }

    public Hotel getHotel() {
        return hotel;
    }

    public void setHotel(Hotel hotel) {
        this.hotel = hotel;
    }

    public Tour getTour() {
        return tour;
    }

    public void setTour(Tour tour) {
        this.tour = tour;
    }
}
