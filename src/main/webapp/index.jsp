<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>RideBooking</title>

    <style>
        body {
            margin: 0;
            font-family: Arial, sans-serif;
            background: #f5f6fa;
        }

        .container {
            width: 90%;
            max-width: 900px;
            margin: 100px auto;
            text-align: center;
        }

        h1 {
            font-size: 42px;
            margin-bottom: 10px;
        }

        .subtitle {
            color: #666;
            margin-bottom: 50px;
        }

        .roles {
            display: flex;
            justify-content: center;
            gap: 30px;
        }

        .card {
            background: white;
            width: 300px;
            padding: 40px 25px;
            border-radius: 12px;
            box-shadow: 0 4px 15px rgba(0,0,0,0.1);
        }

        .card h2 {
            margin-bottom: 15px;
        }

        .card p {
            color: #666;
            margin-bottom: 30px;
        }

        .btn {
            display: inline-block;
            padding: 12px 25px;
            background: #222;
            color: white;
            text-decoration: none;
            border-radius: 6px;
        }

        .btn:hover {
            background: #444;
        }
    </style>
</head>

<body>

<div class="container">

    <h1>RideBooking</h1>

    <p class="subtitle">
        Book a ride or drive passengers with ease.
    </p>

    <div class="roles">

        <!-- Customer -->
        <div class="card">
            <h2>Customer</h2>

            <p>
                Book rides, track your rides and view ride history.
            </p>

            <a class="btn"
               href="<%= request.getContextPath() %>/login.jsp">
                Continue as Customer
            </a>
        </div>

        <!-- Driver -->
        <div class="card">
            <h2>Driver</h2>

            <p>
                Accept ride requests and manage your active rides.
            </p>

            <a class="btn"
               href="<%= request.getContextPath() %>/driver-login.jsp">
                Continue as Driver
            </a>
        </div>

    </div>

</div>

</body>
</html>