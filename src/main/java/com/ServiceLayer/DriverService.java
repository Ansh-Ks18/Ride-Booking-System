package com.ServiceLayer;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;

import com.Dao.DriverDAO;
import com.Dao.VehicleDAO;
import com.hibernate.Config.ConfigUtil;
import com.hibernate.ride.model.Driver;
import com.hibernate.ride.model.Vehicle;
import java.util.List;

public class DriverService {

    private DriverDAO driverDAO = new DriverDAO();

    private VehicleDAO vehicleDAO = new VehicleDAO();


    // =========================
    // REGISTER DRIVER
    // =========================

    public int registerDriver(String name) {

        SessionFactory sf = ConfigUtil.getSessionFactory();
        Session session = sf.openSession();

        Transaction transaction = session.beginTransaction();

        try {

            Driver driver = new Driver();

            driver.setName(name);

            // New driver is available
            driver.setStatus("AVAILABLE");

            driverDAO.save(session, driver);

            transaction.commit();

            return driver.getId();

        } catch (Exception e) {

            if (transaction != null) {
                transaction.rollback();
            }

            e.printStackTrace();
            throw e;

        } finally {

            session.close();
        }
    }
    //login
    
    public Driver loginDriver(String name) {

        SessionFactory sf = ConfigUtil.getSessionFactory();
        Session session = sf.openSession();

        try {

            return driverDAO.findByName(session, name);

        } finally {

            session.close();
        }
    }
    
    // =========================
    // ADD VEHICLE
    // =========================

    public void addVehicle(int driverId,
                           String vehicleNumber,
                           String vehicleModel,
                           String vehicleType,
                           String brand
                           ){

        SessionFactory sf = ConfigUtil.getSessionFactory();
        Session session = sf.openSession();
        Transaction transaction = session.beginTransaction();

        try {

            // Find driver
            Driver driver =
                    driverDAO.findById(session, driverId);

            if (driver == null) {

                throw new RuntimeException(
                        "Driver not found");
            }


            // Check whether driver already has vehicle
            if (driver.getVehicle() != null) {

                throw new RuntimeException(
                        "Driver already has a vehicle");
            }


            // Create Vehicle
            Vehicle vehicle = new Vehicle();

            vehicle.setVehicleNumber(vehicleNumber);
            vehicle.setVehicleModel(vehicleModel);
            vehicle.setVehicleType(vehicleType);
            vehicle.setBrand(brand);

            // These belong to Vehicle according to your model
//            vehicle.setPhone(phone);
//            vehicle.setLicenseNumber(licenseNumber);


            // Connect Driver and Vehicle
            vehicle.setDriver(driver);
            driver.setVehicle(vehicle);


            // Save Vehicle
            vehicleDAO.save(session, vehicle);

            transaction.commit();

            System.out.println(
                    "Vehicle added successfully!");

        } catch (Exception e) {

            if (transaction != null) {
                transaction.rollback();
            }

            System.out.println(
                    "Vehicle registration failed: "
                    + e.getMessage());

        } finally {

            session.close();
        }
    }


    // =========================
    // CHANGE DRIVER STATUS
    // =========================

    public void changeStatus(int driverId,
                             String newStatus) {

        SessionFactory sf = ConfigUtil.getSessionFactory();
        Session session = sf.openSession();
        Transaction transaction = session.beginTransaction();

        try {

            // Find driver
            Driver driver =
                    driverDAO.findById(session, driverId);

            if (driver == null) {

                throw new RuntimeException(
                        "Driver not found");
            }


            // Driver cannot manually change status
            // while he is on a ride
            if ("ON_RIDE".equals(driver.getStatus())) {

                throw new RuntimeException(
                        "Driver is currently on a ride");
            }


            // Validate status
            if (!"AVAILABLE".equals(newStatus)
                    && !"OFFLINE".equals(newStatus)) {

                throw new RuntimeException(
                        "Invalid driver status");
            }


            // Change status
            driver.setStatus(newStatus);

            driverDAO.update(session, driver);

            transaction.commit();

            System.out.println(
                    "Driver status changed to: "
                    + newStatus);

        } catch (Exception e) {

            if (transaction != null) {
                transaction.rollback();
            }

            System.out.println(
                    "Status update failed: "
                    + e.getMessage());

        } finally {

            session.close();
        }
    }
    
    
   
  
}