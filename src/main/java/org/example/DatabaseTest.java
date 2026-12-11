package org.example;

import org.example.dao.CustomerDAO;

public class DatabaseTest {

    public static void main(String[] args) {

        CustomerDAO customerDAO = new CustomerDAO();

        customerDAO.deleteCustomer(21);
    }
}