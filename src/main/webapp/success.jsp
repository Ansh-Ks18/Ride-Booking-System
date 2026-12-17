<%@ page language="java"
    contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>

<!DOCTYPE html>
<html>

<head>

    <meta charset="UTF-8">

    <title>Ride Booked</title>

    <style>

        body {
            margin: 0;
            font-family: Arial, sans-serif;
            background: #f4f6f8;

            display: flex;
            justify-content: center;
            align-items: center;

            min-height: 100vh;
        }

        .success-box {
            background: white;
            width: 400px;
            padding: 40px;

            text-align: center;

            border-radius: 12px;

            box-shadow:
                0 8px 25px rgba(0, 0, 0, 0.1);
        }

        .success-icon {
            font-size: 50px;
            margin-bottom: 15px;
        }

        h1 {
            color: #222;
        }

        p {
            color: #666;
            font-size: 16px;
        }

        .btn {
            display: inline-block;

            margin-top: 20px;
            padding: 12px 20px;

            background: #222;
            color: white;

            text-decoration: none;

            border-radius: 7px;
        }

        .btn:hover {
            background: #444;
        }

    </style>

</head>

<body>

    <div class="success-box">

        <div class="success-icon">
            ✓
        </div>

    <h1>Ride Booked Successfully!</h1>

<p>Your ride request has been created successfully.</p>

<p>
    Your ride is currently waiting for a driver to accept it.
</p>

<div>
<a href="<%= request.getContextPath() %>/book-ride.jsp">
    Book Another Ride
</a>
</div>
<div>
<a href="<%= request.getContextPath() %>/myRides">
    View My Rides
</a>
</div>
    </div>

</body>

</html>