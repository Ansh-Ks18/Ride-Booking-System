package com.Dao;

import java.util.List;

import org.hibernate.Session;

import com.hibernate.ride.model.Ride;

public class RideDAO {

    public Ride findById(Session session, int rideId) {

        return session.find(Ride.class, rideId);
    }

    public void save(Session session, Ride ride) {

        session.persist(ride);
    }

    public void update(Session session, Ride ride) {

        session.merge(ride);
    }

    // Find rides by customer
    public List<Ride> findByCustomer(
            Session session,
            int customerId) {

        String hql =
                "from Ride r where r.customer.id = :customerId";

        return session.createQuery(hql, Ride.class)
                .setParameter("customerId", customerId)
                .getResultList();
    }

    // Find rides by driver
    public List<Ride> findByDriver(
            Session session,
            int driverId) {

        String hql =
                "from Ride r where r.driver.id = :driverId";

        return session.createQuery(hql, Ride.class)
                .setParameter("driverId", driverId)
                .getResultList();
    }

    // Find rides by status
    public List<Ride> findByStatus(
            Session session,
            String status) {

        String hql =
                "from Ride r where r.status = :status";

        return session.createQuery(hql, Ride.class)
                .setParameter("status", status)
                .getResultList();
    }
    
    
    public List<Ride> getRidesByCustomer(Session session, int customerId) {

        String hql =
                "from Ride r " +
                "where r.customer.id = :customerId " +
                "order by r.id desc";

        return session.createQuery(hql, Ride.class)
                .setParameter("customerId", customerId)
                .getResultList();
    }
    
    
    public List<Ride> findByCustomerId(Session session, int customerId) {

        String hql =
                "from Ride r " +
                "where r.customer.id = :customerId " +
                "order by r.id desc";

        return session.createQuery(hql, Ride.class)
                .setParameter("customerId", customerId)
                .getResultList();
    }
    
    
    public List<Ride> findRequestedRides(Session session) {

        String hql =
                "from Ride r " +
                "where r.status = :status " +
                "order by r.id desc";

        return session.createQuery(hql, Ride.class)
                .setParameter("status", "REQUESTED")
                .getResultList();
    }
    
    
    public List<Ride> getDriverActiveRides(Session session, int driverId) {

        String hql =
                "from Ride r " +
                "where r.driver.id = :driverId " +
                "and r.status in ('ACCEPTED', 'ONGOING') " +
                "order by r.id desc";

        return session.createQuery(hql, Ride.class)
                .setParameter("driverId", driverId)
                .getResultList();
    }
    }
