
package com.hexaware.travelmate.report;

import com.hexaware.travelmate.entity.*;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.YearMonth;
import java.util.*;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class ReportGenerator {

    // 1. Get most popular destinations
    public Map<String, Long> GetMostPopularDestinations(
            List<Booking> bookings, int topN) {

        if (bookings == null || topN <= 0) {
            return new LinkedHashMap<>();
        }

        return bookings.stream()
                .filter(b -> b instanceof PackageBooking)
                .map(b -> (PackageBooking) b)
                .filter(b -> b.getFlight() != null)
                .filter(b -> b.getFlight().getDestination() != null)
                .collect(Collectors.groupingBy(
                        b -> b.getFlight().getDestination(),
                        Collectors.counting()
                ))
                .entrySet()
                .stream()
                .sorted(Map.Entry.<String, Long>comparingByValue()
                        .reversed())
                .limit(topN)
                .collect(Collectors.toMap(
                        Map.Entry::getKey,
                        Map.Entry::getValue,
                        (a, b) -> a,
                        LinkedHashMap::new
                ));
    }

    // 2. Get upcoming itinerary by customer
    public List<Booking> GetUpcomingItineraryByCustomer(
            List<Booking> bookings, Customer customer) {

        if (bookings == null || customer == null) {
            return new ArrayList<>();
        }

        LocalDate today = LocalDate.now();

        return bookings.stream()
                .filter(b -> b.getCustomer() != null)
                .filter(b -> b.getCustomer().getCustomerID()
                        == customer.getCustomerID())
                .filter(b -> b.getTravelDate() != null)
                .filter(b -> b.getTravelDate().isAfter(today))
                .sorted(Comparator.comparing(Booking::getTravelDate))
                .collect(Collectors.toList());
    }

    // 3. Get monthly booking revenue
    public Map<YearMonth, BigDecimal> GetMonthlyBookingRevenue(
            List<Booking> bookings) {

        if (bookings == null) {
            return new TreeMap<>();
        }

        return bookings.stream()
                .filter(b -> b.getBookingDate() != null)
                .filter(b -> b.getTotalAmount() != null)
                .collect(Collectors.groupingBy(
                        b -> YearMonth.from(b.getBookingDate()),
                        TreeMap::new,
                        Collectors.reducing(
                                BigDecimal.ZERO,
                                b -> b.getTotalAmount().getAmount(),
                                BigDecimal::add
                        )
                ));
    }

    // 4. Get low inventory alerts
    public List<String> GetLowInventoryAlerts(
            List<Flight> flights,
            List<Hotel> hotels,
            List<Tour> tours,
            int threshold) {

        if (threshold < 0) {
            throw new IllegalArgumentException(
                    "Threshold cannot be negative");
        }

        Stream<String> flightAlerts =
                flights == null ? Stream.empty() :
                        flights.stream()
                                .filter(f -> f.getSeatsAvailable() < threshold)
                                .map(f -> "Flight: " + f.getFlightNumber()
                                        + " - Seats: " + f.getSeatsAvailable());

        Stream<String> hotelAlerts =
                hotels == null ? Stream.empty() :
                        hotels.stream()
                                .filter(h -> h.getRoomsAvailable() < threshold)
                                .map(h -> "Hotel: " + h.getHotelName()
                                        + " - Rooms: " + h.getRoomsAvailable());

        Stream<String> tourAlerts =
                tours == null ? Stream.empty() :
                        tours.stream()
                                .filter(t -> t.getSlotsAvailable() < threshold)
                                .map(t -> "Tour: " + t.getTourName()
                                        + " - Slots: " + t.getSlotsAvailable());

        return Stream.of(flightAlerts, hotelAlerts, tourAlerts)
                .flatMap(stream -> stream)
                .collect(Collectors.toList());
    }

    // 5. Get cancellation rate by type
    public Map<String, Double> GetCancellationRateByType(
            List<Booking> bookings) {

        if (bookings == null) {
            return new LinkedHashMap<>();
        }

        Map<String, List<Booking>> groupedBookings =
                bookings.stream()
                        .filter(b -> b.getBookingType() != null)
                        .collect(Collectors.groupingBy(
                                Booking::getBookingType
                        ));

        Map<String, Double> result = new LinkedHashMap<>();

        groupedBookings.forEach((type, list) -> {

            long totalBookings = list.size();

            long cancelledBookings = list.stream()
                    .filter(b -> "CANCELLED".equalsIgnoreCase(
                            b.getStatus()))
                    .count();

            double cancellationRate =
                    (cancelledBookings * 100.0) / totalBookings;

            result.put(type, cancellationRate);
        });

        return result;
    }

    // 6. Get top spending customers
    public Map<String, BigDecimal> GetTopSpendingCustomers(
            List<Booking> bookings, int topN) {

        if (bookings == null || topN <= 0) {
            return new LinkedHashMap<>();
        }

        Map<Integer, BigDecimal> spending =
                bookings.stream()
                        .filter(b -> b.getCustomer() != null)
                        .filter(b -> b.getTotalAmount() != null)
                        .collect(Collectors.groupingBy(
                                b -> b.getCustomer().getCustomerID(),
                                Collectors.reducing(
                                        BigDecimal.ZERO,
                                        b -> b.getTotalAmount().getAmount(),
                                        BigDecimal::add
                                )
                        ));

        Map<Integer, Customer> customers = new HashMap<>();

        bookings.stream()
                .filter(b -> b.getCustomer() != null)
                .forEach(b -> customers.put(
                        b.getCustomer().getCustomerID(),
                        b.getCustomer()
                ));

        return spending.entrySet()
                .stream()
                .sorted(Map.Entry.<Integer, BigDecimal>
                        comparingByValue().reversed())
                .limit(topN)
                .collect(Collectors.toMap(
                        entry -> {
                            Customer customer = customers.get(entry.getKey());
                            return customer.getFirstName() + " "
                                    + customer.getLastName();
                        },
                        Map.Entry::getValue,
                        (a, b) -> a,
                        LinkedHashMap::new
                ));
    }
}
