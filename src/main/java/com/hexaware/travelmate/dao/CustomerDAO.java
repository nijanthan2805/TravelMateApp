
package com.hexaware.travelmate.dao;

import com.hexaware.travelmate.util.DBConnection;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class CustomerDAO {

    public void getAllCustomers() {

        String query = "select * from customers";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(query);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {

                System.out.println("Customer ID: " + rs.getInt(1));
                System.out.println("Customer Name: " + rs.getString(2));
                System.out.println("--------------------");
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void getCustomerById(int customerId) {

        String query = "select * from customers where customer_id = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(query)) {

            ps.setInt(1, customerId);

            try (ResultSet rs = ps.executeQuery()) {

                if (rs.next()) {
                    System.out.println("Customer ID: " + rs.getInt(1));
                    System.out.println("Customer Name: " + rs.getString(2));
                } else {
                    System.out.println("Customer not found!");
                }
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void addCustomer(String fullName, String email, String passwordHash) {

        String query = "insert into customers (full_name, email_address, password_hash) values (?, ?, ?)";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(query)) {

            ps.setString(1, fullName);
            ps.setString(2, email);
            ps.setString(3, passwordHash);

            int rows = ps.executeUpdate();

            if (rows > 0) {
                System.out.println("Customer added successfully!");
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void updateCustomerName(int customerId, String newName) {

        String query = "update customers set full_name = ? where customer_id = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(query)) {

            ps.setString(1, newName);
            ps.setInt(2, customerId);

            int rows = ps.executeUpdate();

            if (rows > 0) {
                System.out.println("Customer updated successfully!");
            } else {
                System.out.println("Customer not found!");
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void deleteCustomer(int customerId) {

        String query = "delete from customers where customer_id = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(query)) {

            ps.setInt(1, customerId);

            int rows = ps.executeUpdate();

            if (rows > 0) {
                System.out.println("Customer deleted successfully!");
            } else {
                System.out.println("Customer not found!");
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

}
