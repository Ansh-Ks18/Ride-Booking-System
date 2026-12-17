package com.Dao;

import java.util.List;

import org.hibernate.Session;

import com.hibernate.ride.model.Review;

public class ReviewDAO {

    public void save(Session session, Review review) {

        session.persist(review);
    }

    public Review findById(Session session, int reviewId) {

        return session.find(Review.class, reviewId);
    }

    public void update(Session session, Review review) {

        session.merge(review);
    }

    public Review findByRide(Session session, int rideId) {

        String hql = "from Review r where r.ride.id = :rideId";

        return session.createQuery(hql, Review.class)
                .setParameter("rideId", rideId)
                .uniqueResult();
    }

    public List<Review> findByDriver(Session session, int driverId) {

        String hql = "from Review r where r.driver.id = :driverId";

        return session.createQuery(hql, Review.class)
                .setParameter("driverId", driverId)
                .getResultList();
    }

    public List<Review> findByCustomer(Session session, int customerId) {

        String hql = "from Review r where r.customer.id = :customerId";

        return session.createQuery(hql, Review.class)
                .setParameter("customerId", customerId)
                .getResultList();
    }
}