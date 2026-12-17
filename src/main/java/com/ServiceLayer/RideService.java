package com.ServiceLayer;

import java.util.List;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;

import com.Dao.CustomerDAO;
import com.Dao.DriverDAO;
import com.Dao.RideDAO;
import com.hibernate.ride.model.Customer;
import com.hibernate.ride.model.Driver;
import com.hibernate.ride.model.Ride;
import com.Dao.PaymentDAO;
import com.hibernate.ride.model.Payment;

import com.hibernate.Config.ConfigUtil;

public class RideService {

    private RideDAO rideDAO = new RideDAO();
    private CustomerDAO customerDAO = new CustomerDAO();
    private DriverDAO driverDAO = new DriverDAO();
    private PaymentDAO paymentDAO = new PaymentDAO();

    // =========================
    // BOOK RIDE
    // =========================

    public int bookRide(int customerId,
            String pickup,
            String destination) {

SessionFactory sf = ConfigUtil.getSessionFactory();
Session session = sf.openSession();
Transaction transaction = session.beginTransaction();

try {

// 1. Find customer
Customer customer =
        customerDAO.findById(session, customerId);

if (customer == null) {
    throw new RuntimeException("Customer not found");
}

// 2. Find available drivers
//List<Driver> availableDrivers =
//        driverDAO.findAvailableDrivers(session);
//
//// 3. Check driver availability
//if (availableDrivers.isEmpty()) {
//    throw new RuntimeException("No driver is available");
//}
//
//// 4. Select an available driver
//Driver driver = availableDrivers.get(0);

// 5. Create new ride
Ride ride = new Ride();

ride.setPickup(pickup);
ride.setDestination(destination);
ride.setStatus("REQUESTED");

// 6. Connect customer and driver
ride.setCustomer(customer);
//ride.setDriver(driver);

// 7. Save ride
rideDAO.save(session, ride);


// 8. Commit
transaction.commit();

System.out.println("Ride booked successfully!");

// 9. Return Ride ID
return ride.getId();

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


    // =========================
    // ACCEPT RIDE
    // =========================

    public void acceptRide(int rideId, int driverId) {

        SessionFactory sf = ConfigUtil.getSessionFactory();
        Session session = sf.openSession();
        Transaction transaction = session.beginTransaction();

        try {

            // Find ride
            Ride ride = rideDAO.findById(session, rideId);

            if (ride == null) {
                throw new RuntimeException("Ride not found");
            }

            // Ride must be REQUESTED
            if (!"REQUESTED".equals(ride.getStatus())) {
                throw new RuntimeException(
                    "Ride is not available"
                );
            }

            // Find logged-in driver
            Driver driver =
                    driverDAO.findById(session, driverId);

            if (driver == null) {
                throw new RuntimeException(
                    "Driver not found"
                );
            }

            // Driver must be AVAILABLE
            if (!"AVAILABLE".equals(driver.getStatus())) {
                throw new RuntimeException(
                    "Driver is not available"
                );
            }

            // Assign this driver to the ride
            ride.setDriver(driver);

            // Change statuses
            ride.setStatus("ACCEPTED");
            driver.setStatus("ON_RIDE");

            // Save changes
            rideDAO.update(session, ride);
            driverDAO.update(session, driver);

            transaction.commit();

            System.out.println(
                "Ride accepted successfully!"
            );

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
    
    
    // =========================
    // START RIDE
    // =========================

    public void startRide(int rideId,
                          int driverId) {

        SessionFactory sf = ConfigUtil.getSessionFactory();
        Session session = sf.openSession();
        Transaction transaction = session.beginTransaction();

        try {

            // 1. Find ride
            Ride ride =
                    rideDAO.findById(session, rideId);

            if (ride == null) {
                throw new RuntimeException(
                        "Ride not found");
            }

            // 2. Ride must be ACCEPTED
            if (!"ACCEPTED".equals(ride.getStatus())) {
                throw new RuntimeException(
                        "Ride cannot be started");
            }

            // 3. Get assigned driver
            Driver driver = ride.getDriver();

            if (driver == null ||
                    driver.getId() != driverId) {

                throw new RuntimeException(
                        "This driver is not assigned to this ride");
            }

            // 4. Driver must be AVAILABLE
            if (!"ON_RIDE".equals(driver.getStatus())) {
                throw new RuntimeException(
                    "Driver is not assigned to an active ride"
                );
            }

            // 5. Start ride
            ride.setStatus("ONGOING");

            rideDAO.update(session, ride);
            driverDAO.update(session, driver);

            transaction.commit();

            System.out.println(
                    "Ride started successfully!");

        } catch (Exception e) {

            if (transaction != null) {
                transaction.rollback();
            }

            System.out.println(
                    "Ride start failed: "
                    + e.getMessage());

        } finally {

            session.close();
        }
    }


    // =========================
    // COMPLETE RIDE
    // =========================

    public void completeRide(int rideId,
                             int driverId) {

        SessionFactory sf = ConfigUtil.getSessionFactory();
        Session session = sf.openSession();
        Transaction transaction = session.beginTransaction();

        try {

            // 1. Find ride
            Ride ride =
                    rideDAO.findById(session, rideId);

            if (ride == null) {
                throw new RuntimeException(
                        "Ride not found");
            }

            // 2. Ride must be ONGOING
            if (!"ONGOING".equals(ride.getStatus())) {
                throw new RuntimeException(
                        "Ride is not ONGOING");
            }

            // 3. Get assigned driver
            Driver driver = ride.getDriver();

            if (driver == null ||
                    driver.getId() != driverId) {

                throw new RuntimeException(
                        "This driver is not assigned to this ride");
            }

            // 4. Driver must be ON_RIDE
            if (!"ON_RIDE".equals(driver.getStatus())) {
                throw new RuntimeException(
                        "Driver is not currently on a ride");
            }

            // 5. Calculate fare
            double baseFare = 100;
            double distance = 10;
            double perKmRate = 15;

            double fare =
                    baseFare + (distance * perKmRate);

            Payment payment = new Payment();

            payment.setAmount(fare);
            payment.setPaymentMethod("UPI");
            payment.setPaymentStatus("SUCCESS");

            payment.setTransactionId(
                    "TXN" + System.currentTimeMillis());

            payment.setRide(ride);

            ride.setPayment(payment);

            paymentDAO.save(session, payment);

            ride.setStatus("COMPLETED");
            driver.setStatus("AVAILABLE");
            
            // 8. Update both
            rideDAO.update(session, ride);
            driverDAO.update(session, driver);

            transaction.commit();

            System.out.println(
                    "Ride completed successfully!");

            System.out.println(
                    "Fare = ₹" + fare);

        } catch (Exception e) {

            if (transaction != null) {
                transaction.rollback();
            }

            System.out.println(
                    "Ride completion failed: "
                    + e.getMessage());

        } finally {

            session.close();
        }
    }


    // =========================
    // CANCEL RIDE
    // =========================

    public void cancelRide(int rideId,
                           int customerId) {

        SessionFactory sf = ConfigUtil.getSessionFactory();
        Session session = sf.openSession();
        Transaction transaction = session.beginTransaction();

        try {

            // 1. Find ride
            Ride ride =
                    rideDAO.findById(session, rideId);

            if (ride == null) {
                throw new RuntimeException(
                        "Ride not found");
            }

            // 2. Verify customer
            if (ride.getCustomer() == null ||
                    ride.getCustomer().getId() != customerId) {

                throw new RuntimeException(
                        "This ride does not belong to this customer");
            }

            // 3. Check status
            if ("COMPLETED".equals(ride.getStatus())) {
                throw new RuntimeException(
                        "Completed ride cannot be cancelled");
            }

            if ("ONGOING".equals(ride.getStatus())) {
                throw new RuntimeException(
                        "Ongoing ride cannot be cancelled");
            }

            if (!"REQUESTED".equals(ride.getStatus()) &&
                    !"ACCEPTED".equals(ride.getStatus())) {

                throw new RuntimeException(
                        "Ride cannot be cancelled");
            }

            // 4. Cancel ride
            ride.setStatus("CANCELLED");

            // 5. Make driver available
            Driver driver = ride.getDriver();

            if (driver != null) {
                driver.setStatus("AVAILABLE");

                driverDAO.update(session, driver);
            }

            // 6. Update ride
            rideDAO.update(session, ride);

            // 7. Commit
            transaction.commit();

            System.out.println(
                    "Ride cancelled successfully!");

        } catch (Exception e) {

            if (transaction != null) {
                transaction.rollback();
            }

            System.out.println(
                    "Ride cancellation failed: "
                    + e.getMessage());

        } finally {

            session.close();
        }
    }
    
    public List<Ride> getCustomerRides(int customerId) {

        SessionFactory sessionFactory =
                ConfigUtil.getSessionFactory();

        Session session = sessionFactory.openSession();

        try {

            return rideDAO.getRidesByCustomer(
                    session,
                    customerId
            );

        } finally {

            session.close();
        }
    }
    
    public List<Ride> getCustomerRideHistory(int customerId) {

        SessionFactory sf = ConfigUtil.getSessionFactory();
        Session session = sf.openSession();

        try {

            return rideDAO.findByCustomerId(session, customerId);

        } finally {

            session.close();
        }
    }
    
    
    public List<Ride> getRequestedRides() {

        SessionFactory sf = ConfigUtil.getSessionFactory();
        Session session = sf.openSession();

        try {

            return rideDAO.findRequestedRides(session);

        } finally {

            session.close();
        }
    }
    
    
    public List<Ride> getDriverActiveRides(int driverId) {

        SessionFactory sf = ConfigUtil.getSessionFactory();
        Session session = sf.openSession();

        try {

            return rideDAO.getDriverActiveRides(session, driverId);

        } finally {

            session.close();
        }
    }
}