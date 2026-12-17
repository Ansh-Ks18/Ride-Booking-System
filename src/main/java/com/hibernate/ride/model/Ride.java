package com.hibernate.ride.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;

@Entity
@Table(name = "rides")
public class Ride {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    private String pickup;
    private String destination;
    private double fare;
    private String status;

    @ManyToOne
    @JoinColumn(name = "customer_id")
    private Customer customer;

    @OneToOne(mappedBy = "ride")
    private Payment payment;
    
    public Payment getPayment() {
    	return payment;
    }
    
    
    public void setPayment(Payment payment) {
        this.payment = payment;
    }
    @ManyToOne
    @JoinColumn(name = "driver_id")
    private Driver driver;

    public Ride() {
    }

    public Ride(int id, String pickup, String destination,
                double fare, String status,
                Customer customer, Driver driver) {

        this.id = id;
        this.pickup = pickup;
        this.destination = destination;
        this.fare = fare;
        this.status = status;
        this.customer = customer;
        this.driver = driver;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getPickup() {
        return pickup;
    }

    public void setPickup(String pickup) {
        this.pickup = pickup;
    }

    public String getDestination() {
        return destination;
    }

    public void setDestination(String destination) {
        this.destination = destination;
    }

    public double getFare() {
        return fare;
    }

    public void setFare(double fare) {
        this.fare = fare;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public Customer getCustomer() {
        return customer;
    }

    public void setCustomer(Customer customer) {
        this.customer = customer;
    }

    public Driver getDriver() {
        return driver;
    }

    public void setDriver(Driver driver) {
        this.driver = driver;
    }

    @Override
    public String toString() {
        return "Ride [id=" + id +
               ", pickup=" + pickup +
               ", destination=" + destination +
               ", fare=" + fare +
               ", status=" + status +
               ", customer=" + customer +
               ", driver=" + driver + "]";
    }
}