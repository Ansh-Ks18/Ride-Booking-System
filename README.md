# Ride Booking System

A Java-based full-stack Ride Booking System designed to manage customers, drivers, ride bookings, and ride operations. The application provides authentication, session management, and complete ride lifecycle management using a layered architecture.

Home Page
<img width="920" height="437" alt="Screenshot 2026-12-18 131519" src="https://github.com/user-attachments/assets/aed9538f-0408-4eac-95a6-6a752abedac0" />

Customer login 
<img width="791" height="355" alt="Screenshot 2026-12-18 131531" src="https://github.com/user-attachments/assets/63a03487-9e70-4d59-8256-cf06ff284dd7" />

Customer DashBoard
<img width="731" height="365" alt="Screenshot 2026-12-18 131927" src="https://github.com/user-attachments/assets/cc54117c-264a-49e1-b93e-18a5ad9a0901" />

<img width="886" height="395" alt="Screenshot 2026-12-18 131941" src="https://github.com/user-attachments/assets/9fa815ee-7bf5-4fdb-9349-c098c726cc83" />

MyRides History
<img width="881" height="414" alt="Screenshot 2026-12-18 131953" src="https://github.com/user-attachments/assets/e69e80f0-6427-4b20-a0fa-895f356f5fe0" />

Driver DashBoard
<img width="923" height="429" alt="Screenshot 2026-12-18 132021" src="https://github.com/user-attachments/assets/69795617-40f7-4c66-8794-85472ff48c9d" />

MyActive Rides
<img width="878" height="238" alt="Screenshot 2026-12-18 132050" src="https://github.com/user-attachments/assets/b5be50e1-eafc-44a3-b3bf-8225283d5fe6" />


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
