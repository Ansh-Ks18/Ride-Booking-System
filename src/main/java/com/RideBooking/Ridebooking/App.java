package com.RideBooking.Ridebooking;

import java.util.List;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.query.Query;

import com.hibernate.Config.ConfigUtil;
import com.hibernate.ride.model.Customer;
import com.hibernate.ride.model.Driver;
import com.hibernate.ride.model.Ride;

public class App {

    public static void main(String[] args) {

        SessionFactory sf = ConfigUtil.getSessionFactory();

        Session session = null;

        try {

            session = sf.openSession();

            // ============================================================
            // 1. CREATE ENTITIES
            // ============================================================

            Customer customer = new Customer(
                    1,
                    "Rahul",
                    "rahul@gmail.com",
                    "9876543210"
            );

            Driver driver = new Driver(
                    101,
                    "Arjun",
                    "arjun@gmail.com",
                    "PB01AB1234",
                    "AVAILABLE"
            );

            Ride ride1 = new Ride(
                    501,
                    "Delhi",
                    "Noida",
                    350,
                    "COMPLETED",
                    customer,
                    driver
            );

            Ride ride2 = new Ride(
                    502,
                    "Noida",
                    "Gurgaon",
                    500,
                    "COMPLETED",
                    customer,
                    driver
            );


            // ============================================================
            // 2. BIDIRECTIONAL MAPPING
            // ============================================================

            customer.getRides().add(ride1);
            customer.getRides().add(ride2);

            driver.getRides().add(ride1);
            driver.getRides().add(ride2);


            // ============================================================
            // 3. INSERT DATA
            // ============================================================

            Transaction transaction = session.beginTransaction();

            session.persist(customer);
            session.persist(driver);
            session.persist(ride1);
            session.persist(ride2);

            transaction.commit();

            System.out.println("Data saved successfully!");


            // ============================================================
            // 4. FIND BY PRIMARY KEY
            // ============================================================

            Ride ride = session.find(Ride.class, 501);

            if (ride != null) {

                System.out.println("\n----- FIND RIDE -----");

                System.out.println(
                        "Ride: "
                        + ride.getPickup()
                        + " → "
                        + ride.getDestination()
                );

                System.out.println(
                        "Customer: "
                        + ride.getCustomer().getName()
                );

                System.out.println(
                        "Driver: "
                        + ride.getDriver().getName()
                );
            }


            // ============================================================
            // 5. UPDATE USING DIRTY CHECKING
            // ============================================================

            transaction = session.beginTransaction();

            ride = session.find(Ride.class, 501);

            if (ride != null) {

                ride.setFare(700);

                System.out.println(
                        "\nFare changed to: "
                        + ride.getFare()
                );
            }

            transaction.commit();

            System.out.println("Ride updated using dirty checking.");


            // ============================================================
            // 6. CANCEL RIDE
            // ============================================================

            transaction = session.beginTransaction();

            ride = session.find(Ride.class, 501);

            if (ride != null) {

                ride.setStatus("CANCELLED");

                System.out.println(
                        "\nRide status: "
                        + ride.getStatus()
                );
            }

            transaction.commit();


            // ============================================================
            // 7. CHANGE DRIVER STATUS
            // ============================================================

            transaction = session.beginTransaction();

            driver = session.find(Driver.class, 101);

            if (driver != null) {

                driver.setStatus("ON_RIDE");

                System.out.println(
                        "\nDriver status: "
                        + driver.getStatus()
                );
            }

            transaction.commit();


            // ============================================================
            // 8. HQL - GET ALL RIDES
            // ============================================================

            String hql1 = "from Ride";

            Query<Ride> query1 =
                    session.createQuery(hql1, Ride.class);

            List<Ride> allRides =
                    query1.getResultList();

            System.out.println("\n----- ALL RIDES -----");

            for (Ride r : allRides) {
                System.out.println(r);
            }


            // ============================================================
            // 9. HQL - WHERE
            // ============================================================

            String hql2 =
                    "from Ride r where r.fare > 400";

            Query<Ride> query2 =
                    session.createQuery(hql2, Ride.class);

            List<Ride> expensiveRides =
                    query2.getResultList();

            System.out.println("\n----- FARE > 400 -----");

            for (Ride r : expensiveRides) {
                System.out.println(r);
            }


            // ============================================================
            // 10. HQL - CUSTOMER ID
            // ============================================================

            String hql3 =
                    "from Ride r "
                    + "where r.customer.id = :customerId";

            Query<Ride> query3 =
                    session.createQuery(hql3, Ride.class);

            query3.setParameter("customerId", 1);

            List<Ride> customerRides =
                    query3.getResultList();

            System.out.println("\n----- CUSTOMER RIDES -----");

            for (Ride r : customerRides) {

                System.out.println(
                        r.getPickup()
                        + " → "
                        + r.getDestination()
                );
            }


            // ============================================================
            // 11. HQL - DRIVER ID
            // ============================================================

            String hql4 =
                    "from Ride r "
                    + "where r.driver.id = :driverId";

            Query<Ride> query4 =
                    session.createQuery(hql4, Ride.class);

            query4.setParameter("driverId", 101);

            List<Ride> driverRides =
                    query4.getResultList();

            System.out.println("\n----- DRIVER RIDES -----");

            for (Ride r : driverRides) {

                System.out.println(
                        r.getPickup()
                        + " → "
                        + r.getDestination()
                );
            }


            // ============================================================
            // 12. MULTIPLE CONDITIONS
            // ============================================================

            String hql5 =
                    "from Ride r "
                    + "where r.driver.id = :driverId "
                    + "and r.status = :status";

            Query<Ride> query5 =
                    session.createQuery(hql5, Ride.class);

            query5.setParameter("driverId", 101);
            query5.setParameter("status", "COMPLETED");

            List<Ride> completedRides =
                    query5.getResultList();

            System.out.println("\n----- COMPLETED RIDES -----");

            for (Ride r : completedRides) {

                System.out.println(
                        r.getId()
                        + " | "
                        + r.getPickup()
                        + " → "
                        + r.getDestination()
                );
            }


            // ============================================================
            // 13. NAMED PARAMETER
            // ============================================================

            String hql6 =
                    "from Driver d "
                    + "where d.status = :status";

            Query<Driver> query6 =
                    session.createQuery(hql6, Driver.class);

            query6.setParameter("status", "AVAILABLE");

            List<Driver> availableDrivers =
                    query6.getResultList();

            System.out.println("\n----- AVAILABLE DRIVERS -----");

            for (Driver d : availableDrivers) {
                System.out.println(d.getName());
            }


            // ============================================================
            // 14. SUM
            // ============================================================

            String hql7 =
                    "select sum(r.fare) from Ride r";

            Query<Double> query7 =
                    session.createQuery(hql7, Double.class);

            Double totalFare =
                    query7.getSingleResult();

            System.out.println(
                    "\nTotal Fare: "
                    + totalFare
            );


            // ============================================================
            // 15. COUNT + GROUP BY
            // ============================================================

            String hql8 =
                    "select r.driver.id, count(r) "
                    + "from Ride r "
                    + "group by r.driver.id";

            Query<Object[]> query8 =
                    session.createQuery(
                            hql8,
                            Object[].class
                    );

            List<Object[]> driverRideCounts =
                    query8.getResultList();

            System.out.println("\n----- RIDES PER DRIVER -----");

            for (Object[] row : driverRideCounts) {

                System.out.println(
                        "Driver ID: "
                        + row[0]
                        + " | Rides: "
                        + row[1]
                );
            }


            // ============================================================
            // 16. CUSTOMER NAME
            // ============================================================

            String hql9 =
                    "from Ride r "
                    + "where r.customer.name = :name";

            Query<Ride> query9 =
                    session.createQuery(hql9, Ride.class);

            query9.setParameter("name", "Rahul");

            List<Ride> rahulRides =
                    query9.getResultList();

            System.out.println("\n----- RAHUL'S RIDES -----");

            for (Ride r : rahulRides) {

                System.out.println(
                        r.getPickup()
                        + " → "
                        + r.getDestination()
                );
            }


            // ============================================================
            // 17. DRIVER NAME
            // ============================================================

            String hql10 =
                    "from Ride r "
                    + "where r.driver.name = :name";

            Query<Ride> query10 =
                    session.createQuery(
                            hql10,
                            Ride.class
                    );

            query10.setParameter("name", "Arjun");

            List<Ride> arjunRides =
                    query10.getResultList();

            System.out.println("\n----- ARJUN'S RIDES -----");

            for (Ride r : arjunRides) {

                System.out.println(
                        r.getPickup()
                        + " → "
                        + r.getDestination()
                );
            }


            // ============================================================
            // 18. MAX FARE
            // ============================================================

            String maxHql =
                    "select max(r.fare) from Ride r";

            Double maxFare =
                    session.createQuery(
                            maxHql,
                            Double.class
                    ).getSingleResult();

            System.out.println(
                    "\nMaximum Fare: "
                    + maxFare
            );


            // ============================================================
            // 19. MIN FARE
            // ============================================================

            String minHql =
                    "select min(r.fare) from Ride r";

            Double minFare =
                    session.createQuery(
                            minHql,
                            Double.class
                    ).getSingleResult();

            System.out.println(
                    "Minimum Fare: "
                    + minFare
            );


            // ============================================================
            // 20. AVG FARE
            // ============================================================

            String avgHql =
                    "select avg(r.fare) from Ride r";

            Double averageFare =
                    session.createQuery(
                            avgHql,
                            Double.class
                    ).getSingleResult();

            System.out.println(
                    "Average Fare: "
                    + averageFare
            );


            // ============================================================
            // 21. ORDER BY
            // ============================================================

            String orderHql =
                    "from Ride r "
                    + "order by r.fare desc";

            List<Ride> sortedRides =
                    session.createQuery(
                            orderHql,
                            Ride.class
                    ).getResultList();

            System.out.println(
                    "\n----- RIDES BY HIGHEST FARE -----"
            );

            for (Ride r : sortedRides) {

                System.out.println(
                        r.getId()
                        + " | "
                        + r.getFare()
                );
            }


            // ============================================================
            // 22. PAGINATION
            // ============================================================

            String paginationHql =
                    "from Ride r "
                    + "order by r.id";

            Query<Ride> paginationQuery =
                    session.createQuery(
                            paginationHql,
                            Ride.class
                    );

            // Start from record 0
            paginationQuery.setFirstResult(0);

            // Get only 5 records
            paginationQuery.setMaxResults(5);

            List<Ride> page =
                    paginationQuery.getResultList();

            System.out.println(
                    "\n----- PAGINATION -----"
            );

            for (Ride r : page) {
                System.out.println(r);
            }


            // ============================================================
            // 23. LIKE
            // ============================================================

            String likeHql =
                    "from Customer c "
                    + "where c.name like :name";

            Query<Customer> likeQuery =
                    session.createQuery(
                            likeHql,
                            Customer.class
                    );

            likeQuery.setParameter(
                    "name",
                    "Rah%"
            );

            List<Customer> customers =
                    likeQuery.getResultList();

            System.out.println(
                    "\n----- CUSTOMER NAME LIKE RAH -----"
            );

            for (Customer c : customers) {
                System.out.println(c.getName());
            }


            // ============================================================
            // 24. BETWEEN
            // ============================================================

            String betweenHql =
                    "from Ride r "
                    + "where r.fare between :min and :max";

            Query<Ride> betweenQuery =
                    session.createQuery(
                            betweenHql,
                            Ride.class
                    );

            betweenQuery.setParameter("min", 300.0);
            betweenQuery.setParameter("max", 600.0);

            List<Ride> ridesBetween =
                    betweenQuery.getResultList();

            System.out.println(
                    "\n----- FARE BETWEEN 300 AND 600 -----"
            );

            for (Ride r : ridesBetween) {
                System.out.println(r);
            }


            // ============================================================
            // 25. IN
            // ============================================================

            String inHql =
                    "from Ride r "
                    + "where r.status in :statuses";

            Query<Ride> inQuery =
                    session.createQuery(
                            inHql,
                            Ride.class
                    );

            inQuery.setParameter(
                    "statuses",
                    List.of("COMPLETED", "CANCELLED")
            );

            List<Ride> selectedRides =
                    inQuery.getResultList();

            System.out.println(
                    "\n----- COMPLETED OR CANCELLED -----"
            );

            for (Ride r : selectedRides) {
                System.out.println(r);
            }


            // ============================================================
            // 26. JOIN
            // ============================================================

            String joinHql =
                    "select r "
                    + "from Ride r "
                    + "join r.customer c "
                    + "where c.name = :name";

            Query<Ride> joinQuery =
                    session.createQuery(
                            joinHql,
                            Ride.class
                    );

            joinQuery.setParameter(
                    "name",
                    "Rahul"
            );

            List<Ride> joinedRides =
                    joinQuery.getResultList();

            System.out.println(
                    "\n----- JOIN CUSTOMER -----"
            );

            for (Ride r : joinedRides) {
                System.out.println(r);
            }


            // ============================================================
            // 27. JOIN FETCH
            // ============================================================
            //
            // JOIN FETCH loads Ride + Customer together.
            // Useful for avoiding unnecessary lazy-loading queries.
            // ============================================================

            String fetchHql =
                    "select r "
                    + "from Ride r "
                    + "join fetch r.customer "
                    + "join fetch r.driver";

            List<Ride> fetchedRides =
                    session.createQuery(
                            fetchHql,
                            Ride.class
                    ).getResultList();

            System.out.println(
                    "\n----- JOIN FETCH -----"
            );

            for (Ride r : fetchedRides) {

                System.out.println(
                        r.getPickup()
                        + " → "
                        + r.getDestination()
                        + " | Customer: "
                        + r.getCustomer().getName()
                        + " | Driver: "
                        + r.getDriver().getName()
                );
            }


            // ============================================================
            // 28. DISTINCT
            // ============================================================

            String distinctHql =
                    "select distinct r.customer "
                    + "from Ride r";

            List<Customer> distinctCustomers =
                    session.createQuery(
                            distinctHql,
                            Customer.class
                    ).getResultList();

            System.out.println(
                    "\n----- DISTINCT CUSTOMERS -----"
            );

            for (Customer c : distinctCustomers) {
                System.out.println(c.getName());
            }


            // ============================================================
            // 29. FIRST LEVEL CACHE
            // ============================================================

            Ride r1 =
                    session.find(Ride.class, 501);

            Ride r2 =
                    session.find(Ride.class, 501);

            System.out.println(
                    "\nSame object: "
                    + (r1 == r2)
            );


            // ============================================================
            // 30. LAZY LOADING
            // ============================================================

            Customer c =
                    session.find(Customer.class, 1);

            System.out.println(
                    "\nCustomer: "
                    + c.getName()
            );

            System.out.println(
                    "Customer rides:"
            );

            for (Ride r : c.getRides()) {

                System.out.println(
                        r.getPickup()
                        + " → "
                        + r.getDestination()
                );
            }


            // ============================================================
            // 31. REFRESH
            // ============================================================

            Ride refreshRide =
                    session.find(Ride.class, 501);

            if (refreshRide != null) {

                session.refresh(refreshRide);

                System.out.println(
                        "\nRide refreshed from database."
                );
            }


            // ============================================================
            // 32. DETACH
            // ============================================================

            Ride detachedRide =
                    session.find(Ride.class, 501);

            session.detach(detachedRide);

            System.out.println(
                    "Ride detached from persistence context."
            );


            // ============================================================
            // 33. CLEAR FIRST LEVEL CACHE
            // ============================================================

            session.clear();

            System.out.println(
                    "First-level cache cleared."
            );


            // ============================================================
            // 34. MERGE
            // ============================================================
            //
            // merge() is used when an entity is detached.
            // ============================================================

            Ride detached =
                    new Ride();

            detached.setId(501);
            detached.setFare(800);

            transaction =
                    session.beginTransaction();

            Ride managed =
                    session.merge(detached);

            transaction.commit();

            System.out.println(
                    "\nDetached object merged."
            );


            // ============================================================
            // 35. REALISTIC RIDE COMPLETION
            // ============================================================

            transaction =
                    session.beginTransaction();

            Ride activeRide =
                    session.find(Ride.class, 502);

            Driver rideDriver =
                    session.find(Driver.class, 101);

            if (activeRide != null &&
                rideDriver != null) {

                activeRide.setStatus("COMPLETED");

                rideDriver.setStatus("AVAILABLE");
            }

            transaction.commit();

            System.out.println(
                    "\nRide completed and driver available."
            );


            // ============================================================
            // 36. TRANSACTION + ROLLBACK
            // ============================================================

            transaction =
                    session.beginTransaction();

            try {

                Ride rollbackRide =
                        session.find(Ride.class, 502);

                rollbackRide.setFare(-100);

                // Simulate validation failure
                if (rollbackRide.getFare() < 0) {
                    throw new RuntimeException(
                            "Fare cannot be negative!"
                    );
                }

                transaction.commit();

            } catch (Exception e) {

                if (transaction != null) {
                    transaction.rollback();
                }

                System.out.println(
                        "\nTransaction rolled back: "
                        + e.getMessage()
                );
            }


            // ============================================================
            // 37. DELETE
            // ============================================================
            //
            // Do not execute this automatically.
            //
            // Example:
            //
            // transaction = session.beginTransaction();
            //
            // Ride deleteRide =
            //         session.find(Ride.class, 502);
            //
            // if (deleteRide != null) {
            //     session.remove(deleteRide);
            // }
            //
            // transaction.commit();
            //
            // ============================================================


            System.out.println(
                    "\n===== HIBERNATE PRACTICE COMPLETED ====="
            );


        } catch (Exception e) {

            e.printStackTrace();

        } finally {

            if (session != null) {
                session.close();
            }

            sf.close();
        }
    }
}