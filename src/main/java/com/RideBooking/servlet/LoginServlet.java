package com.RideBooking.servlet;

import java.io.IOException;

import com.ServiceLayer.CustomerService;
import com.hibernate.ride.model.Customer;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/login")
public class LoginServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    private CustomerService customerService;

    @Override
    public void init() throws ServletException {

        customerService = new CustomerService();
    }

    @Override
    protected void doPost(
            HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        String email = request.getParameter("email");
        String password = request.getParameter("password");

        if (email == null || email.trim().isEmpty()) {

            response.getWriter().println(
                    "<h2>Email is required</h2>"
            );

            return;
        }
        
        if (password == null || password.trim().isEmpty()) {

            response.getWriter().println(
                "<h2>Password is required</h2>"
            );

            return;
        }

        if (password.length() < 6) {

            response.getWriter().println(
                "<h2>Password must contain at least 6 characters</h2>"
            );

            return;
        }

        try {

            Customer customer =
                    customerService.loginCustomer(email,password);

            if (customer == null) {

                response.getWriter().println(
                        "<h2>Invalid email</h2>"
                );
                
                

                return;
            }

            // Create session
            HttpSession session = request.getSession();

            session.setAttribute(
                    "customerId",
                    customer.getId()
            );

            session.setAttribute(
                    "customerName",
                    customer.getName()
            );

            session.setAttribute(
                    "customerEmail",
                    customer.getEmail()
            );

            // Go to home page
            response.sendRedirect(request.getContextPath()+"/book-ride.jsp");

        } catch (Exception e) {

            e.printStackTrace();

            response.getWriter().println(
                    "<h2>Login failed</h2>"
            );

            response.getWriter().println(
                    "<p>" + e.getMessage() + "</p>"
            );
        }
    }
}