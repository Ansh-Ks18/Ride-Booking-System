package com.Dao;

import java.util.List;

import org.hibernate.Session;

import com.hibernate.ride.model.Driver;

public class DriverDAO {

    public Driver findById(Session session, int driverId) {

        return session.find(Driver.class, driverId);
    }

    
    
    public Driver findByName(Session session, String name) {

        String hql =
                "from Driver d " +
                "where d.name = :name";

        return session.createQuery(hql, Driver.class)
                .setParameter("name", name)
                .uniqueResult();
    }

    
    
    public List<Driver> findAvailableDrivers(Session session) {

        String hql =
                "from Driver d where d.status = :status";

        return session.createQuery(hql, Driver.class)
                .setParameter("status", "AVAILABLE")
                .getResultList();
    }

    

    public void update(Session session, Driver driver) {

        session.merge(driver);
    }
    
    
    public void save(Session session,Driver driver) {
    	 session.persist(driver);
    }
    
}