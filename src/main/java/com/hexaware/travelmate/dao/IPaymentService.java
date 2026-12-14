package com.hexaware.travelmate.dao;

import com.hexaware.travelmate.entity.Payment;
import com.hexaware.travelmate.entity.Money;
import java.util.List;

public interface IPaymentService {

    Payment getPaymentById(int paymentId);

    List<Payment> getAllPayments();

    void addPayment(Payment paymentData);

    void updatePayment(Payment paymentData);

    void deletePayment(int paymentId);

    void processPayment(int bookingId, Money amount);

    void refundPayment(int paymentId, Money amount);
}