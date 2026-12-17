package com.RideBooking.servlet;

import java.io.IOException;

import com.ServiceLayer.DriverService;
import com.hibernate.ride.model.Driver;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/driverLogin")
public class DriverLoginServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    private DriverService driverService;

    @Override
    public void init() throws ServletException {
        driverService = new DriverService();
    }

    @Override
    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response)
            throws ServletException, IOException {

        String name = request.getParameter("name");

        if (name == null || name.trim().isEmpty()) {
            response.getWriter().println(
                "<h2>Driver name is required</h2>"
            );
            return;
        }

        try {

            Driver driver = driverService.loginDriver(name);

            if (driver == null) {
                response.getWriter().println(
                    "<h2>Driver not found</h2>"
                );
                return;
            }

            // Create driver session
            HttpSession session = request.getSession();

            session.setAttribute("driverId", driver.getId());
            session.setAttribute("driverName", driver.getName());

            // Go through DriverDashboardServlet
            response.sendRedirect(
                request.getContextPath() + "/driverDashboard"
            );

        } catch (Exception e) {

            e.printStackTrace();

            response.getWriter().println(
                "<h2>Driver login failed</h2>"
            );

            response.getWriter().println(
                "<p>" + e.getMessage() + "</p>"
            );
        }
    }
}