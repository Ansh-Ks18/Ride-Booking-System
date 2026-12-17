package com.ServiceLayer;

import java.util.List;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;

import com.Dao.CustomerDAO;
import com.Dao.RideDAO;
import com.hibernate.Config.ConfigUtil;
import com.hibernate.ride.model.Customer;
import com.hibernate.ride.model.Ride;

public class CustomerService {

    private CustomerDAO customerDAO = new CustomerDAO();
    private RideDAO rideDAO = new RideDAO();


    // =========================
    // REGISTER CUSTOMER
    // =========================

    public int registerCustomer(String name,
            String email,
            String phone,String password) {

SessionFactory sf =
ConfigUtil.getSessionFactory();

Session session = sf.openSession();

Transaction transaction =
session.beginTransaction();

try {

// 1. Create customer
Customer customer = new Customer();

customer.setName(name);
customer.setEmail(email);
customer.setPhone(phone);
customer.setPassword(password);

// 2. Save customer
customerDAO.save(session, customer);

// 3. Commit
transaction.commit();

// 4. Return generated Customer ID
return customer.getId();

} catch (Exception e) {

if (transaction != null) {
transaction.rollback();
}

System.out.println(
"Customer registration failed: "
+ e.getMessage());

return -1;

} finally {

session.close();
}
}

    // =========================
    // GET CUSTOMER RIDES
    // =========================

    public List<Ride> getCustomerRides(int customerId) {

        SessionFactory sf = ConfigUtil.getSessionFactory();
        Session session = sf.openSession();

        try {

            Customer customer =
                    customerDAO.findById(session, customerId);

            if (customer == null) {
                throw new RuntimeException("Customer not found");
            }

            return rideDAO.findByCustomer(session, customerId);

        } catch (Exception e) {

            System.out.println(
                    "Could not get customer rides: "
                    + e.getMessage()
            );

            return null;

        } finally {

            session.close();
        }
    }
    
    //login
    public Customer loginCustomer(
            String email,
            String password) {

        SessionFactory sf = ConfigUtil.getSessionFactory();
        Session session = sf.openSession();

        try {

            return customerDAO.findByEmailAndPassword(
                    session,
                    email,
                    password
            );

        } finally {

            session.close();
        }
    }}