package com.Dao;

import org.hibernate.Session;

import com.hibernate.ride.model.Vehicle;

public class VehicleDAO {

    public void save(Session session, Vehicle vehicle) {
        session.persist(vehicle);
    }

    public Vehicle findById(Session session, int vehicleId) {
        return session.find(Vehicle.class, vehicleId);
    }

    public void update(Session session, Vehicle vehicle) {
        session.merge(vehicle);
    }
}