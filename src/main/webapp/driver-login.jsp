<!DOCTYPE html>
<html>

<head>
    <title>Driver Login</title>

    <style>
        * {
            margin: 0;
            padding: 0;
            box-sizing: border-box;
        }

        body {
            font-family: Arial, sans-serif;
            background: #f4f7fb;
            min-height: 100vh;

            display: flex;
            justify-content: center;
            align-items: center;
        }

        .container {
            width: 380px;
            background: white;
            padding: 35px;
            border-radius: 12px;
            box-shadow: 0 8px 25px rgba(0, 0, 0, 0.1);
        }

        h1 {
            text-align: center;
            margin-bottom: 30px;
            color: #222;
            font-size: 28px;
        }

        label {
            display: block;
            margin-bottom: 8px;
            color: #444;
            font-weight: bold;
        }

        input {
            width: 100%;
            padding: 12px;
            margin-bottom: 20px;

            border: 1px solid #ccc;
            border-radius: 7px;

            font-size: 15px;
            outline: none;
        }

        input:focus {
            border-color: #222;
        }

        button {
            width: 100%;
            padding: 12px;

            background: #222;
            color: white;

            border: none;
            border-radius: 7px;

            font-size: 16px;
            cursor: pointer;
        }

        button:hover {
            background: #444;
        }

        a {
            display: block;
            text-align: center;
            margin-top: 20px;

            color: #333;
            text-decoration: none;
            font-size: 14px;
        }

        a:hover {
            text-decoration: underline;
        }
    </style>

</head>

<body>

    <div class="container">

        <h1>Driver Login</h1>

<form action="<%= request.getContextPath() %>/driverLogin" method="post">
            <label>Driver Name:</label>

            <input type="text"
                   name="name"
                   required>

            <button type="submit">
                Login
            </button>

        </form>

        <a href="driver-register.jsp">
            New Driver? Register
        </a>

    </div>

</body>

</html>