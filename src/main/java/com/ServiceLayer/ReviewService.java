package com.ServiceLayer;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;

import com.Dao.CustomerDAO;
import com.Dao.ReviewDAO;
import com.Dao.RideDAO;
import com.hibernate.Config.ConfigUtil;
import com.hibernate.ride.model.Customer;
import com.hibernate.ride.model.Review;
import com.hibernate.ride.model.Ride;

public class ReviewService {

    private ReviewDAO reviewDAO = new ReviewDAO();
    private RideDAO rideDAO = new RideDAO();
    private CustomerDAO customerDAO = new CustomerDAO();

    public void addReview(
            int rideId,
            int customerId,
            int rating,
            String comment) {

        SessionFactory sf = ConfigUtil.getSessionFactory();
        Session session = sf.openSession();
        Transaction transaction = session.beginTransaction();

        try {

            // 1. Find ride
            Ride ride = rideDAO.findById(session, rideId);

            if (ride == null) {
                throw new RuntimeException("Ride not found");
            }

            // 2. Find customer
            Customer customer = customerDAO.findById(session, customerId);

            if (customer == null) {
                throw new RuntimeException("Customer not found");
            }

            // 3. Check customer owns the ride
            if (ride.getCustomer() == null ||
                ride.getCustomer().getId() != customerId) {

                throw new RuntimeException(
                        "Customer does not own this ride");
            }

            // 4. Ride must be completed
            if (!"COMPLETED".equals(ride.getStatus())) {

                throw new RuntimeException(
                        "Review can be added only after ride is completed");
            }

            // 5. Validate rating
            if (rating < 1 || rating > 5) {

                throw new RuntimeException(
                        "Rating must be between 1 and 5");
            }

            // 6. Validate comment
            if (comment == null || comment.trim().isEmpty()) {

                throw new RuntimeException(
                        "Comment cannot be empty");
            }

            // 7. Check whether ride already has a review
            Review existingReview = reviewDAO.findByRide(session, rideId);

            if (existingReview != null) {

                throw new RuntimeException(
                        "This ride has already been reviewed");
            }

            // 8. Create review
            Review review = new Review();

            review.setRating(rating);
            review.setComment(comment);
            review.setCustomer(customer);
            review.setDriver(ride.getDriver());
            review.setRide(ride);

            // 9. Save
            reviewDAO.save(session, review);

            // 10. Commit
            transaction.commit();

            System.out.println("Review added successfully!");
            System.out.println("Review ID: " + review.getId());

        } catch (Exception e) {

            if (transaction != null) {
                transaction.rollback();
            }

            System.out.println("Review failed: " + e.getMessage());

        } finally {

            session.close();
        }
    }
}