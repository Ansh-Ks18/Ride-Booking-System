package com.Dao;

import org.hibernate.Session;

import com.hibernate.ride.model.Payment;

public class PaymentDAO {

    // Save payment
    public void save(Session session, Payment payment) {

        session.persist(payment);
    }


    // Find payment by ID
    public Payment findById(Session session, int paymentId) {

        return session.find(Payment.class, paymentId);
    }


    // Update payment
    public void update(Session session, Payment payment) {

        session.merge(payment);
    }
}