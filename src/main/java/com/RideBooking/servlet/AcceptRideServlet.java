package com.RideBooking.servlet;

import java.io.IOException;

import com.ServiceLayer.RideService;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/AcceptRideServlet")
public class AcceptRideServlet extends HttpServlet {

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

        HttpSession session = request.getSession(false);

        // Check driver login
        if (session == null ||
            session.getAttribute("driverId") == null) {

            response.sendRedirect(
                request.getContextPath() + "/driver-login.jsp"
            );
            return;
        }

        // Get driver ID from session
        Integer driverId =
            (Integer) session.getAttribute("driverId");

        // Get ride ID from URL
        String rideIdParam =
            request.getParameter("rideId");

        if (rideIdParam == null ||
            rideIdParam.trim().isEmpty()) {

            response.getWriter().println(
                "Ride ID is required"
            );
            return;
        }

        try {

            int rideId =
                Integer.parseInt(rideIdParam);

            System.out.println("Ride ID = " + rideId);
            System.out.println("Driver ID = " + driverId);

            rideService.acceptRide(
                rideId,
                driverId
            );

            response.sendRedirect(
                request.getContextPath()
                + "/driverDashboard"
            );

        } catch (NumberFormatException e) {

            response.getWriter().println(
                "Invalid Ride ID"
            );

        } catch (Exception e) {

            e.printStackTrace();

            response.getWriter().println(
                "<h2>Unable to accept ride</h2>"
            );

            response.getWriter().println(
                "<p>" + e.getMessage() + "</p>"
            );
        }
    }
}