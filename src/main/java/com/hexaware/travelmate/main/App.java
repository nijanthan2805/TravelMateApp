
package com.hexaware.travelmate.main;

import com.hexaware.travelmate.entity.*;
import com.hexaware.travelmate.util.DBConnection;
import java.sql.Connection;
import com.hexaware.travelmate.report.ReportGenerator;

import java.sql.SQLException;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

public class App {

    public static void main(String[] args) throws SQLException {

        Connection con = DBConnection.getConnection();

        System.out.println("Connection status: " + !con.isClosed());

        System.out.println("===== TRAVELMATE BOOKING SYSTEM =====");

        // 1. Create customer
        Customer customer = new Customer(
                1, "John", "David", "P123456"
        );

        System.out.println("\nCustomer: "
                + customer.getFirstName() + " "
                + customer.getLastName());

        // 2. Create travel services
        Flight flight = new Flight(
                101, "AI202", "Singapore", 50, 5000
        );

        Hotel hotel = new Hotel(201, "Taj Hotel", 20, 3000);
        Tour tour = new Tour(301, "City Tour", 30, 2000);

        // 3. Runtime polymorphism
        System.out.println("\n--- Service Availability ---");

        List<Bookable> services = new ArrayList<>();

        services.add(flight);
        services.add(hotel);
        services.add(tour);

        for (Bookable service : services) {

            System.out.println("Available: "
                    + service.checkAvailability(2));

            service.reserve(2);
        }

        // 4. Inventory validation
        System.out.println("\n--- Inventory Validation ---");

        try {
            flight.reserve(100);
        } catch (IllegalArgumentException e) {
            System.out.println("Booking rejected: " + e.getMessage());
        }

        // 5. Create package booking
        System.out.println("\n--- Package Booking ---");

        PackageBooking booking = new PackageBooking(
                1001,
                customer,
                LocalDate.now(),
                "PENDING",
                flight,
                hotel,
                tour
        );

        booking.setTravelDate(LocalDate.now().plusDays(15));

        customer.addBooking(booking);

        System.out.println("Booking ID: " + booking.getBookingID());

        System.out.println("Total Amount: "
                + booking.getTotalAmount().getCurrency() + " "
                + booking.getTotalAmount().getAmount());

        // 6. Confirm booking
        booking.confirm();

        System.out.println("Booking Status: " + booking.getStatus());

        // 7. Create payment
        System.out.println("\n--- Payment Details ---");

        Payment payment = new Payment(
                501,
                booking,
                LocalDateTime.now(),
                booking.getTotalAmount(),
                "UPI",
                "completed"
        );

        System.out.println("Payment ID: " + payment.getPaymentID());
        System.out.println("Payment Amount: " + payment.getAmount());
        System.out.println("Payment Method: " + payment.getPaymentMethod());
        System.out.println("Payment Status: " + payment.getPaymentStatus());

        // 8. Cancellation test
        System.out.println("\n--- Cancellation Test ---");

        booking.setStatus("COMPLETED");

        try {
            booking.cancel();
        } catch (IllegalStateException e) {
            System.out.println(e.getMessage());
        }

        // 9. Display customer itinerary
        System.out.println("\n--- Customer Itinerary ---");

        System.out.println(customer.getFullItinerary());

        // 10. Release reserved services
        System.out.println("--- Available Inventory ---");

        for (Bookable service : services) {
            service.release(2);
        }

        System.out.println("Flight Seats: " + flight.getSeatsAvailable());
        System.out.println("Hotel Rooms: " + hotel.getRoomsAvailable());
        System.out.println("Tour Slots: " + tour.getSlotsAvailable());

        // 11. Generate reports
        System.out.println("\n===== TRAVELMATE REPORTS =====");

        ReportGenerator report = new ReportGenerator();

        List<Booking> bookings = new ArrayList<>();
        bookings.add(booking);

        List<Flight> flights = new ArrayList<>();
        flights.add(flight);

        List<Hotel> hotels = new ArrayList<>();
        hotels.add(hotel);

        List<Tour> tours = new ArrayList<>();
        tours.add(tour);

        // Report 1: Most popular destinations
        System.out.println("\n--- Most Popular Destinations ---");

        Map<String, Long> destinations =
                report.GetMostPopularDestinations(bookings, 3);

        if (destinations.isEmpty()) {
            System.out.println("No destination data available.");
        } else {
            destinations.forEach((destination, count) ->
                    System.out.println("Destination: " + destination
                            + " | Bookings: " + count));
        }

        // Report 2: Upcoming itinerary
        System.out.println("\n--- Upcoming Itinerary ---");

        List<Booking> itinerary =
                report.GetUpcomingItineraryByCustomer(bookings, customer);

        if (itinerary.isEmpty()) {
            System.out.println("No upcoming bookings found.");
        } else {
            for (Booking upcomingBooking : itinerary) {
                System.out.println(upcomingBooking);
                System.out.println();
            }
        }

        // Report 3: Monthly booking revenue
        System.out.println("--- Monthly Booking Revenue ---");

        Map<java.time.YearMonth, java.math.BigDecimal> revenue =
                report.GetMonthlyBookingRevenue(bookings);

        if (revenue.isEmpty()) {
            System.out.println("No revenue data available.");
        } else {
            revenue.forEach((month, amount) ->
                    System.out.println("Month: " + month
                            + " | Revenue: INR " + amount));
        }

        // Report 4: Low inventory alerts
        System.out.println("\n--- Low Inventory Alerts ---");

        List<String> alerts =
                report.GetLowInventoryAlerts(
                        flights, hotels, tours, 10
                );

        if (alerts.isEmpty()) {
            System.out.println("No low inventory alerts.");
        } else {
            alerts.forEach(System.out::println);
        }

        // Report 5: Cancellation rate by type
        System.out.println("\n--- Cancellation Rate By Type ---");

        Map<String, Double> cancellationRates =
                report.GetCancellationRateByType(bookings);

        if (cancellationRates.isEmpty()) {
            System.out.println("No cancellation data available.");
        } else {
            cancellationRates.forEach((type, rate) ->
                    System.out.println("Booking Type: " + type
                            + " | Cancellation Rate: "
                            + String.format("%.1f", rate) + "%"));
        }

        // Report 6: Top spending customers
        System.out.println("\n--- Top Spending Customers ---");

        Map<String, java.math.BigDecimal> topCustomers =
                report.GetTopSpendingCustomers(bookings, 3);

        if (topCustomers.isEmpty()) {
            System.out.println("No customer spending data available.");
        } else {
            topCustomers.forEach((name, amount) ->
                    System.out.println("Customer: " + name
                            + " | Total Spending: INR " + amount));
        }

        System.out.println("\n===== EXECUTION COMPLETED =====");
    }
}
