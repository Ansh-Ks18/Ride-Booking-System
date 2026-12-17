package com.hibernate.ride.model;

import java.util.ArrayList;
import java.util.List;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;

@Entity
@Table(name = "drivers")
public class Driver {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int id;

    private String name;
    private String email;
    private String carNumber;
    private String status;

    @OneToMany(mappedBy = "driver")
    private List<Ride>rides= new ArrayList<>();
    
   
    @OneToOne(mappedBy = "driver")
    private Vehicle vehicle;
    
    public Driver() {
    }

    public Driver(int id, String name, String email,
                  String carNumber, String status) {
        this.id = id;
        this.name = name;
        this.email = email;
        this.carNumber = carNumber;
        this.status = status;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getCarNumber() {
        return carNumber;
    }

    public void setCarNumber(String carNumber) {
        this.carNumber = carNumber;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }
    
    public List<Ride> getRides() {
        return rides;
    }

    public Vehicle getVehicle() {
        return vehicle;
    }

    public void setVehicle(Vehicle vehicle) {
        this.vehicle = vehicle;
    }
    
    @Override
    public String toString() {
        return "Driver [id=" + id +
               ", name=" + name +
               ", email=" + email +
               ", carNumber=" + carNumber +
               ", status=" + status + "]";
    }
}