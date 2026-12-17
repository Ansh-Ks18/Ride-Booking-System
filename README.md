# Ride Booking System

A Java-based full-stack Ride Booking System designed to manage customers, drivers, ride bookings, and ride operations. The application provides authentication, session management, and complete ride lifecycle management using a layered architecture.

## Features

- **User Authentication:** Secure user login and session management.
- **Customer Management:** Manage customer details and records.
- **Driver Management:** Manage driver information and operations.
- **Ride Booking:** Allow customers to book rides.
- **Ride Management:** Handle ride lifecycle operations.
- **Database Operations:** Perform CRUD operations using Hibernate/JPA.
- **REST APIs:** Expose application functionality through RESTful APIs.

## Technologies Used

| Technology | Purpose |
|---|---|
| Java | Backend programming |
| Servlets | Request handling |
| JSP | Frontend development |
| Hibernate / JPA | ORM and database operations |
| MySQL | Database |
| Jersey | REST API development |
| JDBC | Database connectivity |

## Architecture

The application follows a layered architecture:

- **Servlet Layer:** Handles incoming HTTP requests.
- **Service Layer:** Contains business logic.
- **DAO Layer:** Manages database interactions.
- **Entity Layer:** Represents database entities.

## Project Modules

1. Authentication and Session Management
2. Customer Management
3. Driver Management
4. Ride Booking
5. Ride Lifecycle Management
6. RESTful API Integration

## Database

MySQL is used as the relational database, while Hibernate/JPA handles entity mapping and database operations.

## Getting Started

### Prerequisites

- Java Development Kit (JDK)
- Eclipse IDE
- Apache Tomcat Server
- MySQL Server
- Maven (if configured in the project)

### Installation

1. Clone the repository:

   ```bash
   git clone https://github.com/Ansh-Ks18/Ride-Booking-System.git
   ```

2. Import the project into Eclipse.

3. Configure your MySQL database connection.

4. Configure Apache Tomcat Server in Eclipse.

5. Build and run the application.

## Learning Outcomes

- Practical implementation of Core Java concepts.
- Understanding Servlet and JSP-based web development.
- Working with Hibernate/JPA and ORM concepts.
- Implementing layered architecture (Servlet-Service-DAO).
- Developing RESTful APIs using Jersey.
- Performing database operations using MySQL.

## Author

**Anshu Kumar**

GitHub: [Ansh-Ks18](https://github.com/Ansh-Ks18)

---

*This project was developed for learning and practicing Java-based full-stack application development.*
