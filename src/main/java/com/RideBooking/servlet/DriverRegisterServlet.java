package com.RideBooking.servlet;

import java.io.IOException;

import com.ServiceLayer.DriverService;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/driverRegister")
public class DriverRegisterServlet extends HttpServlet {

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

            driverService.registerDriver(name);

            response.sendRedirect(
                    request.getContextPath() + "/driver-login.jsp"
            );

        } catch (Exception e) {

            e.printStackTrace();

            response.getWriter().println(
                    "<h2>Driver registration failed</h2>"
            );

            response.getWriter().println(
                    "<p>" + e.getMessage() + "</p>"
            );
        }
    }
}