package com.RideBooking.servlet;

import java.io.IOException;

import com.ServiceLayer.RideService;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/BookRideServlet")
public class BookRideServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    private RideService rideService;

    @Override
    public void init() throws ServletException {
        rideService = new RideService();
    }

    @Override
    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response)
            throws ServletException, IOException {

        String pickup = request.getParameter("pickup");
        String destination = request.getParameter("destination");

        if (pickup == null || pickup.trim().isEmpty()) {
            response.getWriter().println("Pickup is required");
            return;
        }

        if (destination == null || destination.trim().isEmpty()) {
            response.getWriter().println("Destination is required");
            return;
        }

        HttpSession session = request.getSession(false);

        if (session == null ||
            session.getAttribute("customerId") == null) {

            response.sendRedirect(
                request.getContextPath() + "/login.jsp"
            );
            return;
        }

        Integer customerId =
                (Integer) session.getAttribute("customerId");

        try {

            rideService.bookRide(
                    customerId,
                    pickup,
                    destination
            );

            response.sendRedirect(
                request.getContextPath() + "/success.jsp"
            );

        } catch (Exception e) {

            e.printStackTrace();

            response.getWriter().println(
                "<h2>Ride booking failed</h2>"
            );

            response.getWriter().println(
                "<p>" + e.getMessage() + "</p>"
            );
        }
    }
}