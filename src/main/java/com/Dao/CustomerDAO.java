package com.Dao;

import org.hibernate.Session;

import com.hibernate.ride.model.Customer;

public class CustomerDAO {

    public Customer findById(Session session, int customerId) {

        return session.find(Customer.class, customerId);
    }
    
    
    public void save(Session session, Customer customer) {

        session.persist(customer);
    }
    
    public Customer findByEmailAndPassword(
            Session session,
            String email,
            String password) {

        String hql =
                "from Customer c " +
                "where c.email = :email " +
                "and c.password = :password";

        return session.createQuery(hql, Customer.class)
                .setParameter("email", email)
                .setParameter("password", password)
                .uniqueResult();
    }
}