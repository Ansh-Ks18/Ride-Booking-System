package com.RideBooking.servlet;

import java.io.IOException;

import com.ServiceLayer.RideService;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/StartRideServlet")
public class StartRideServlet extends HttpServlet {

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

        if (session == null ||
            session.getAttribute("driverId") == null) {

            response.sendRedirect(
                request.getContextPath() + "/driver-login.jsp"
            );
            return;
        }

        Integer driverId =
                (Integer) session.getAttribute("driverId");

        String rideIdParam =
                request.getParameter("rideId");

        if (rideIdParam == null ||
            rideIdParam.trim().isEmpty()) {

            response.getWriter().println(
                "<h2>Ride ID is required</h2>"
            );
            return;
        }

        try {

            int rideId = Integer.parseInt(rideIdParam);

            System.out.println("Starting ride: " + rideId);
            System.out.println("Driver: " + driverId);

            rideService.startRide(rideId, driverId);

            response.sendRedirect(
                request.getContextPath() + "/driverDashboard"
            );

        } catch (NumberFormatException e) {

            response.getWriter().println(
                "<h2>Invalid Ride ID</h2>"
            );

        } catch (Exception e) {

            e.printStackTrace();

            response.getWriter().println(
                "<h2>Unable to start ride</h2>"
            );

            response.getWriter().println(
                "<p>" + e.getMessage() + "</p>"
            );
        }
    }
}








