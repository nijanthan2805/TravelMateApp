
package com.hexaware.travelmate.dao;

import com.hexaware.travelmate.entity.Customer;
import com.hexaware.travelmate.entity.Booking;
import java.util.List;

public interface ICustomerService {

    void addCustomer(Customer customer);

    Customer getCustomerById(int customerId);

    List<Customer> getAllCustomers();

    void updateCustomer(Customer customer);

    void deleteCustomer(int customerId);

    void addBooking(int customerId, Booking booking);

    String getFullItinerary(int customerId);
}
