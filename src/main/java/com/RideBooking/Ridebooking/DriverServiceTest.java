package com.RideBooking.Ridebooking;

import java.util.List;

import com.Dao.RideDAO;
import com.ServiceLayer.*;
import com.hibernate.ride.model.Customer;
import com.hibernate.ride.model.Driver;
import com.hibernate.ride.model.Ride;
import com.hibernate.ride.model.Vehicle;

public class DriverServiceTest {

    public static void main(String[] args) {

        DriverService driverService = new DriverService();
        CustomerService customerService = new CustomerService();
        RideService rideService = new RideService();
        ReviewService reviewService = new ReviewService();

        // ==========================================
        // 1. REGISTER DRIVER
        // ==========================================

        int driverId = driverService.registerDriver("Rahul");

        if (driverId == -1) {
            System.out.println("Driver registration failed.");
            return;
        }

        System.out.println("Driver ID: " + driverId);


        // ==========================================
        // 2. ADD VEHICLE
        // ==========================================

        driverService.addVehicle(
                driverId,
                "DL01AB1234",
                "Swift",
                "SEDAN",
                "Maruti"
        );


        // ==========================================
        // 3. MAKE DRIVER AVAILABLE
        // ==========================================

        driverService.changeStatus(
                driverId,
                "AVAILABLE"
        );


        // ==========================================
        // 4. REGISTER CUSTOMER
        // ==========================================

        int customerId = customerService.registerCustomer(
                "Anshu",
                "anshu@gmail.com",
                "9876543210"
        );

        if (customerId == -1) {
            System.out.println("Customer registration failed.");
            return;
        }

        System.out.println("Customer ID: " + customerId);


        // ==========================================
        // 5. BOOK RIDE
        // ==========================================

        int rideId = rideService.bookRide(
                customerId,
                "Chandigarh Sector 17",
                "Chandigarh Airport"
        );

        if (rideId == -1) {
            System.out.println("Ride booking failed.");
            return;
        }

        System.out.println("Ride ID: " + rideId);


        // ==========================================
        // 6. ACCEPT RIDE
        // ==========================================

        rideService.acceptRide(
                rideId,
                driverId
        );


        // ==========================================
        // 7. START RIDE
        // ==========================================

        rideService.startRide(
                rideId,
                driverId
        );


        // ==========================================
        // 8. COMPLETE RIDE
        // ==========================================

        rideService.completeRide(
                rideId,
                driverId
        );


        // ==========================================
        // 9. ADD REVIEW
        // ==========================================

        reviewService.addReview(
                rideId,
                customerId,
                5,
                "Very good driver and smooth ride."
        );


        // ==========================================
        // TEST COMPLETED
        // ==========================================

        System.out.println();
        System.out.println("=================================");
        System.out.println("   RIDE BOOKING TEST COMPLETED");
        System.out.println("=================================");
   


        List<Ride> rides =
                customerService.getCustomerRides(customerId);

        System.out.println("===== CUSTOMER RIDE HISTORY =====");

        if (rides == null || rides.isEmpty()) {

            System.out.println("No rides found.");

        } else {

            for (Ride ride : rides) {

                System.out.println(
                        "Ride ID: " + ride.getId()
                        + " | Pickup: " + ride.getPickup()
                        + " | Destination: " + ride.getDestination()
                        + " | Status: " + ride.getStatus()
                );
            }
    
    }
    }}