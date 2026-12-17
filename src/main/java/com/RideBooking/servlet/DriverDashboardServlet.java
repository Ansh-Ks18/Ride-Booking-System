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

@WebServlet("/driverDashboard")
public class DriverDashboardServlet extends HttpServlet {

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

        // 1. Get existing driver session
        HttpSession session = request.getSession(false);

        // 2. Check whether driver is logged in
        if (session == null ||
            session.getAttribute("driverId") == null) {

            response.sendRedirect(
                    request.getContextPath() + "/driver-login.jsp"
            );

            return;
        }

        // 3. Get logged-in driver's ID
        Integer driverId =
                (Integer) session.getAttribute("driverId");

        try {

            // 4. Get new ride requests
            List<Ride> requestedRides =
                    rideService.getRequestedRides();

            System.out.println(
            	    "REQUESTED RIDES COUNT = " + requestedRides.size()
            	);
            // 5. Get this driver's active rides
            List<Ride> activeRides =
                    rideService.getDriverActiveRides(driverId);

            // 6. Send both lists to JSP
            request.setAttribute(
                    "requestedRides",
                    requestedRides
            );

            request.setAttribute(
                    "activeRides",
                    activeRides
            );

            // 7. Open dashboard
            request.getRequestDispatcher(
                    "/driver-dashboard.jsp"
            ).forward(request, response);

        } catch (Exception e) {

            e.printStackTrace();

            response.getWriter().println(
                    "<h2>Unable to load driver dashboard</h2>"
            );

            response.getWriter().println(
                    "<p>" + e.getMessage() + "</p>"
            );
        }
    }
}