package com.RideBooking.servlet;

import java.io.IOException;

import com.ServiceLayer.CustomerService;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/register")
public class RegisterServlet extends HttpServlet {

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

    	String name = request.getParameter("name");
    	String email = request.getParameter("email");
    	String phone = request.getParameter("phone");
    	String password = request.getParameter("password");

    	if (name == null || name.trim().isEmpty()
    	        || email == null || email.trim().isEmpty()
    	        || phone == null || phone.trim().isEmpty()
    	        || password == null || password.trim().isEmpty()) {

    	    response.getWriter().println(
    	        "<h2>All fields are required</h2>"
    	    );

    	    return;
    	}

    	if (password.length() < 6) {

    	    response.getWriter().println(
    	        "<h2>Password must contain at least 6 characters</h2>"
    	    );

    	    return;
    	}

    	int customerId =
    	        customerService.registerCustomer(
    	                name,
    	                email,
    	                phone,
    	                password
    	        );

    	if (customerId == -1) {

    	    response.getWriter().println(
    	        "<h2>Registration failed.</h2>"
    	    );

    	} else {

    	    response.sendRedirect(
    	        request.getContextPath() + "/login.jsp"
    	    );
    	}
    }
}


