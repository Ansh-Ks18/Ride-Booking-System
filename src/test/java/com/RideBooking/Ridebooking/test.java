package com.RideBooking.Ridebooking;

import com.ServiceLayer.DriverService;

public class test {

    public static void main(String[] args) {

        DriverService driverService = new DriverService();

        int driverId = driverService.registerDriver("Rike");
        System.out.println("Driver registered successfully");

    }
}