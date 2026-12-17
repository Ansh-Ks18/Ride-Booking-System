<%@ page import="java.util.List" %>
<%@ page import="com.hibernate.ride.model.Ride" %>

<!DOCTYPE html>
<html>
<head>

    <meta charset="UTF-8">

    <title>My Rides</title>

    <style>

        body {
            font-family: Arial, sans-serif;
            background: #f5f6fa;
            margin: 0;
            padding: 40px;
        }

        .container {
            max-width: 1000px;
            margin: auto;
        }

        h1 {
            margin-bottom: 25px;
        }

        .ride-card {
            background: white;
            padding: 20px;
            margin-bottom: 20px;
            border-radius: 10px;
            box-shadow: 0 2px 8px rgba(0,0,0,0.08);
        }

        .ride-card p {
            margin: 8px 0;
        }

        .status {
            font-weight: bold;
        }

        .back-btn {
            display: inline-block;
            margin-top: 20px;
            padding: 10px 18px;
            background: #222;
            color: white;
            text-decoration: none;
            border-radius: 6px;
        }

    </style>

</head>

<body>

<div class="container">

    <h1>My Ride History</h1>

    <%
        List<Ride> rides =
            (List<Ride>) request.getAttribute("rides");

        if (rides == null || rides.isEmpty()) {
    %>

        <div class="ride-card">

            <h3>No rides found</h3>

            <p>
                You have not booked any rides yet.
            </p>

        </div>

    <%
        } else {

            for (Ride ride : rides) {
    %>

        <div class="ride-card">

            <p>
                <strong>Ride ID:</strong>
                <%= ride.getId() %>
            </p>

            <p>
                <strong>Pickup:</strong>
                <%= ride.getPickup() %>
            </p>

            <p>
                <strong>Destination:</strong>
                <%= ride.getDestination() %>
            </p>

            <p>
                <strong>Status:</strong>
                <span class="status">
                    <%= ride.getStatus() %>
                </span>
            </p>

            <%
                if (ride.getDriver() != null) {
            %>

                <p>
                    <strong>Driver:</strong>
                    <%= ride.getDriver().getName() %>
                </p>

            <%
                } else {
            %>

                <p>
                    <strong>Driver:</strong>
                    Not assigned
                </p>

            <%
                }
            %>

        </div>

    <%
            }
        }
    %>

    <a class="back-btn"
       href="<%= request.getContextPath() %>/book-ride.jsp">
        Book Another Ride
    </a>

</div>

</body>
</html>