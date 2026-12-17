package com.RideBooking.servlet;

import java.io.IOException;

import com.ServiceLayer.RideService;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/CompleteRideServlet")
public class CompleteRideServlet extends HttpServlet {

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

        // 1. Check driver session
        HttpSession session = request.getSession(false);

        if (session == null ||
            session.getAttribute("driverId") == null) {

            response.sendRedirect(
                    request.getContextPath() + "/driver-login.jsp"
            );

            return;
        }

        // 2. Get driver ID from session
        Integer driverId =
                (Integer) session.getAttribute("driverId");

        // 3. Get ride ID from URL
        String rideIdParam =
                request.getParameter("rideId");

        if (rideIdParam == null || rideIdParam.trim().isEmpty()) {

            response.getWriter().println(
                    "<h2>Ride ID is required</h2>"
            );

            return;
        }

        int rideId;

        try {

            rideId = Integer.parseInt(rideIdParam);

        } catch (NumberFormatException e) {

            response.getWriter().println(
                    "<h2>Invalid Ride ID</h2>"
            );

            return;
        }

        try {

            // 4. Complete the ride
            rideService.completeRide(
                    rideId,
                    driverId
            );

            // 5. Return to driver dashboard
            response.sendRedirect(
                    request.getContextPath()
                    + "/driver-dashboard"
            );

        } catch (Exception e) {

            e.printStackTrace();

            response.getWriter().println(
                    "<h2>Unable to complete ride</h2>"
            );

            response.getWriter().println(
                    "<p>" + e.getMessage() + "</p>"
            );
        }
    }
}