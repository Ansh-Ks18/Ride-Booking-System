package com.RideBooking.servlet;

import java.io.IOException;
import java.util.List;

import com.ServiceLayer.RideService;
import com.hibernate.ride.model.Ride;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/myRides")
public class MyRidesServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    private RideService rideService;

    @Override
    public void init() throws ServletException {
        rideService = new RideService();
    }

    @Override
    protected void doGet(HttpServletRequest request,
                          HttpServletResponse response)
            throws ServletException, IOException {

        // Get logged-in customer's session
        HttpSession session = request.getSession(false);

        if (session == null ||
            session.getAttribute("customerId") == null) {

            response.sendRedirect(
                    request.getContextPath() + "/login.jsp");

            return;
        }

        // Get customer ID
        Integer customerId =
                (Integer) session.getAttribute("customerId");

        try {

            // Get ride history
            List<Ride> rides =
                    rideService.getCustomerRideHistory(customerId);

            // Send rides to JSP
            request.setAttribute("rides", rides);

            // Open JSP
            request.getRequestDispatcher("/my-rides.jsp")
                   .forward(request, response);

        } catch (Exception e) {

            e.printStackTrace();

            response.getWriter().println(
                    "<h2>Unable to load ride history</h2>");

            response.getWriter().println(
                    "<p>" + e.getMessage() + "</p>");
        }
    }
}