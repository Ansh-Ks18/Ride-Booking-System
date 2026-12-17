<%@ page import="java.util.List" %>
<%@ page import="com.hibernate.ride.model.Ride" %>

<!DOCTYPE html>
<html>

<head>

    <meta charset="UTF-8">
    <title>Driver Dashboard</title>

    <style>

        body {
            margin: 0;
            font-family: Arial, sans-serif;
            background: #f5f6fa;
        }

        .navbar {
            background: #222;
            color: white;
            padding: 18px 40px;
            display: flex;
            justify-content: space-between;
        }

        .container {
            width: 90%;
            max-width: 1100px;
            margin: 40px auto;
        }

        .card {
            background: white;
            padding: 25px;
            margin-bottom: 20px;
            border-radius: 10px;
            box-shadow: 0 2px 8px rgba(0,0,0,0.08);
        }

        .ride-info {
            margin: 10px 0;
        }

        .status {
            font-weight: bold;
        }

        .btn {
            display: inline-block;
            margin-top: 15px;
            padding: 10px 20px;
            background: #222;
            color: white;
            text-decoration: none;
            border-radius: 6px;
        }

        .btn:hover {
            background: #444;
        }

        .empty {
            text-align: center;
            padding: 30px;
        }

        .section {
            margin-top: 35px;
        }

    </style>

</head>

<body>

<div class="navbar">

    <div>
        <strong>RideBooking</strong>
    </div>

    <div>
        Driver Dashboard
    </div>

</div>


<div class="container">

    <h1>Driver Dashboard</h1>


    <!-- ============================= -->
    <!-- NEW RIDE REQUESTS -->
    <!-- ============================= -->

    <div class="section">

        <h2>New Ride Requests</h2>

        <%
            List<Ride> requestedRides =
                (List<Ride>) request.getAttribute("requestedRides");

            if (requestedRides == null || requestedRides.isEmpty()) {
        %>

            <div class="card empty">

                <h3>No new ride requests</h3>

                <p>
                    There are currently no rides waiting for a driver.
                </p>

            </div>

        <%
            } else {

                for (Ride ride : requestedRides) {
        %>

            <div class="card">

                <div class="ride-info">
                    <strong>Ride ID:</strong>
                    <%= ride.getId() %>
                </div>

                <div class="ride-info">
                    <strong>Pickup:</strong>
                    <%= ride.getPickup() %>
                </div>

                <div class="ride-info">
                    <strong>Destination:</strong>
                    <%= ride.getDestination() %>
                </div>

                <div class="ride-info">

                    <strong>Status:</strong>

                    <span class="status">
                        <%= ride.getStatus() %>
                    </span>

                </div>


                <% if ("REQUESTED".equals(ride.getStatus())) { %>

                    <a class="btn"
                       href="<%= request.getContextPath() %>/AcceptRideServlet?rideId=<%= ride.getId() %>">

                        Accept Ride

                    </a>

                <% } %>

            </div>

        <%
                }
            }
        %>

    </div>


    <!-- ============================= -->
    <!-- DRIVER'S ACTIVE RIDES -->
    <!-- ============================= -->

    <div class="section">

        <h2>My Active Rides</h2>

        <%
            List<Ride> activeRides =
                (List<Ride>) request.getAttribute("activeRides");

            if (activeRides == null || activeRides.isEmpty()) {
        %>

            <div class="card empty">

                <h3>No active rides</h3>

                <p>
                    You currently have no accepted or ongoing rides.
                </p>

            </div>

        <%
            } else {

                for (Ride ride : activeRides) {
        %>

            <div class="card">

                <div class="ride-info">
                    <strong>Ride ID:</strong>
                    <%= ride.getId() %>
                </div>

                <div class="ride-info">
                    <strong>Pickup:</strong>
                    <%= ride.getPickup() %>
                </div>

                <div class="ride-info">
                    <strong>Destination:</strong>
                    <%= ride.getDestination() %>
                </div>

                <div class="ride-info">

                    <strong>Status:</strong>

                    <span class="status">
                        <%= ride.getStatus() %>
                    </span>

                </div>


                <!-- ACCEPTED → START -->

                <% if ("ACCEPTED".equals(ride.getStatus())) { %>

                    <a class="btn"
                       href="<%= request.getContextPath() %>/StartRideServlet?rideId=<%= ride.getId() %>">

                        Start Ride

                    </a>

                <% } %>


                <!-- ONGOING → COMPLETE -->

                <% if ("ONGOING".equals(ride.getStatus())) { %>

                    <a class="btn"
                       href="<%= request.getContextPath() %>/CompleteRideServlet?rideId=<%= ride.getId() %>">

                        Complete Ride

                    </a>

                <% } %>

            </div>

        <%
                }
            }
        %>

    </div>

</div>

</body>

</html>