# 🚖 Ride Booking System

A Java-based full-stack web application that allows customers to book rides and drivers to manage ride requests and ride operations.

The application is developed using Java, Servlets, JSP, Hibernate/JPA, MySQL, and Jersey REST API. It follows a layered architecture to separate request handling, business logic, and database operations.

The main objective of this project is to understand how a real-world Java web application works internally, from receiving an HTTP request to processing business logic and storing data in a database.

---

# 📸 Application Screenshots

## 1. Home Page

The home page acts as the entry point of the application. It provides access to the available customer and driver functionalities.

<img width="100%" alt="Ride Booking Home Page" src="https://github.com/user-attachments/assets/aed9538f-0408-4eac-95a6-6a752abedac0" />

## 2. Customer Login

Customers can log in to access their accounts. Authentication helps identify users and manage their sessions.

<img width="100%" alt="Customer Login Page" src="https://github.com/user-attachments/assets/63a03487-9e70-4d59-8256-cf06ff284dd7" />

## 3. Customer Dashboard

The customer dashboard provides access to ride-related operations and customer functionalities.

<img width="100%" alt="Customer Dashboard" src="https://github.com/user-attachments/assets/cc54117c-264a-49e1-b93e-18a5ad9a0901" />

<img width="100%" alt="Customer Dashboard Additional View" src="https://github.com/user-attachments/assets/9fa815ee-7bf5-4fdb-9349-c098c726cc83" />

## 4. My Rides – Ride History

Customers can view their previous ride records and track their ride history.

<img width="100%" alt="Customer Ride History" src="https://github.com/user-attachments/assets/e69e80f0-6427-4b20-a0fa-895f356f5fe0" />

## 5. Driver Dashboard

The driver dashboard provides access to driver-related operations and ride management functionalities.

<img width="100%" alt="Driver Dashboard" src="https://github.com/user-attachments/assets/69795617-40f7-4c66-8794-85472ff48c9d" />

## 6. My Active Rides

Drivers can view their active ride records and manage their ongoing ride operations.

<img width="100%" alt="Driver Active Rides" src="https://github.com/user-attachments/assets/b5be50e1-eafc-44a3-b3bf-8225283d5fe6" />

---

# ✨ Features

### 1. User Authentication and Session Management
- Provides customer and driver login functionality.
- Uses session management to maintain user login state across requests.
- Supports role-based access to customer and driver functionalities.

### 2. Customer Management
- Manages customer information and records.
- Provides access to customer-related ride operations.

### 3. Driver Management
- Manages driver information.
- Supports driver-related ride operations.

### 4. Ride Booking
- Allows customers to book rides.
- Handles ride booking operations through the application's backend.

### 5. Ride Lifecycle Management
- Manages ride-related operations throughout the ride lifecycle.
- Maintains ride records and their associated operations.

### 6. Database Operations
- Performs Create, Read, Update, and Delete (CRUD) operations.
- Uses Hibernate/JPA for object-relational mapping.
- Uses MySQL for persistent data storage.

### 7. RESTful API Integration
- Develops REST APIs using Jersey.
- Provides an API-based approach for exposing application functionality.

---

# 🛠️ Technologies Used

| Technology | Why It Is Used |
|---|---|
| Java | Implements backend logic and application functionality. |
| Servlets | Handles HTTP requests and responses. |
| JSP | Creates dynamic web pages. |
| Hibernate | Simplifies database operations using ORM. |
| JPA | Provides standard ORM specifications and entity mapping. |
| MySQL | Stores application data persistently. |
| JDBC | Provides Java database connectivity. |
| Jersey | Implements RESTful web services. |
| Apache Tomcat | Runs the Java web application and manages Servlet execution. |

---

# 🏗️ Application Architecture

The application follows a layered architecture using the Servlet-Service-DAO design approach.

The purpose of this architecture is to separate responsibilities so that request handling, business logic, and database operations remain independent.

## Understanding Each Layer

### 1. Servlet Layer – Request Handling

**Responsibility:** Receives HTTP requests from the browser and sends HTTP responses.

For example:
- Customer submits the login form.
- Servlet receives the login request.
- Servlet extracts the submitted username and password.
- Servlet passes the required information to the Service Layer.
- Based on the result, it forwards or redirects the user to the appropriate page.

**Think of it as:** The receptionist who receives a request and sends it to the correct department.

### 2. Service Layer – Business Logic

**Responsibility:** Contains the actual business rules and application logic.

For example:
- Validates customer login information.
- Processes ride booking operations.
- Applies business rules before saving or updating records.
- Coordinates operations between the Servlet and DAO layers.

**Think of it as:** The manager who decides how a request should be processed.

### 3. DAO Layer – Database Operations

DAO stands for Data Access Object.

**Responsibility:** Communicates with the database.

For example:
- Save customer information.
- Retrieve driver records.
- Fetch ride history.
- Update ride information.
- Delete records when required.

Hibernate/JPA is used to perform object-relational database operations.

**Think of it as:** The department responsible for retrieving and storing records.

### 4. Entity Layer – Data Representation

**Responsibility:** Represents application data as Java objects.

For example, the application can represent:
- Customer
- Driver
- Ride

These entity classes map Java objects to database tables using ORM mappings.

**Think of it as:** The forms containing the actual information that needs to be stored.

## Complete Request Flow

Consider a customer booking a ride.

1. Customer submits the ride booking form.
2. Servlet receives the HTTP request.
3. Servlet extracts the required form data.
4. Servlet calls the Service Layer.
5. Service Layer executes the business logic.
6. Service Layer calls the DAO Layer.
7. DAO Layer uses Hibernate/JPA to interact with MySQL.
8. Database stores the ride information.
9. The result travels back through the application layers.
10. Servlet forwards or redirects the customer to the appropriate JSP page.

### Architecture Flow Diagram

```text
              CUSTOMER / DRIVER
                      |
                      v
                JSP FRONTEND
                      |
                      v
               HTTP REQUEST
                      |
                      v
               SERVLET LAYER
                      |
                      v
                SERVICE LAYER
                      |
                      v
                  DAO LAYER
                      |
                      v
               HIBERNATE / JPA
                      |
                      v
                 MYSQL DATABASE
                      |
                      v
              RESULT / RESPONSE
                      |
                      v
                 JSP FRONTEND
```

---

# 📚 Project Modules Explained

| Module | Responsibility |
|---|---|
| Authentication | Handles user login and session management. |
| Customer Management | Manages customer information. |
| Driver Management | Manages driver information and operations. |
| Ride Booking | Processes customer ride bookings. |
| Ride Lifecycle | Handles ride-related operations and records. |
| REST API | Exposes application functionality through REST endpoints. |

---

# 🗄️ Database and ORM

The application uses MySQL as its relational database.

Hibernate/JPA handles the mapping between Java objects and relational database tables.

### What is ORM?

ORM stands for Object Relational Mapping.

It connects two different worlds:

- Java uses objects and classes.
- MySQL uses tables, rows, and columns.

Hibernate helps map Java entities to database tables and performs database operations without requiring manual SQL for every operation.

### Why Hibernate/JPA?

- Reduces repetitive JDBC code.
- Supports entity mapping.
- Simplifies CRUD operations.
- Supports HQL and object-oriented database querying.

---

# ⚙️ Getting Started

## Prerequisites

Before running the application, make sure you have:

- Java Development Kit (JDK)
- Eclipse IDE
- Apache Tomcat Server
- MySQL Server
- MySQL Workbench (optional)
- Maven (if configured in the project)

## Installation and Setup

### Step 1: Clone the Repository

```bash
git clone https://github.com/Ansh-Ks18/Ride-Booking-System.git
```

### Step 2: Import into Eclipse

1. Open Eclipse.
2. Select File → Import.
3. Select Existing Projects into Workspace or the appropriate Maven import option.
4. Browse to the cloned project folder.
5. Finish the import.

### Step 3: Configure MySQL

1. Start your MySQL server.
2. Create or configure the required database.
3. Update the database connection settings in the application's Hibernate configuration.
4. Verify the database username and password.

### Step 4: Configure Apache Tomcat

1. Open the Servers view in Eclipse.
2. Add your installed Apache Tomcat server.
3. Add the Ride Booking System project to the server.
4. Start the server.

### Step 5: Run the Application

Right-click the project and select:

```text
Run As → Run on Server
```

Open the application using the context path configured in Tomcat.

---

# 🎯 Key Learning Outcomes

Through this project, I practiced and explored:

- Java-based web application development.
- HTTP request and response handling using Servlets.
- Dynamic web page development using JSP.
- Session management and authentication.
- Layered architecture using Servlet-Service-DAO.
- Object Relational Mapping using Hibernate/JPA.
- CRUD operations and database connectivity.
- RESTful web service development using Jersey.
- MySQL database integration.
- Deployment of Java web applications using Apache Tomcat.

---

# 👨‍💻 Author

**Anshu Kumar**

GitHub: [Ansh-Ks18](https://github.com/Ansh-Ks18)

---

*Built as a practical Java full-stack development project to understand real-world web application architecture, backend development, and database integration.*
