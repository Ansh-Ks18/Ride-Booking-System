package com.RideBooking.Ridebooking;

import java.util.List;

import com.ServiceLayer.CustomerService;
import com.hibernate.ride.model.Ride;

public class ReviewServiceTest {

    public static void main(String[] args) {

        CustomerService customerService = new CustomerService();

        int customerId = 1; // use actual customer ID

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
    }
}