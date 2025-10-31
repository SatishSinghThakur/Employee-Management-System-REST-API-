# Employee Management System API

This project is a secure and scalable RESTful API for a comprehensive Employee Management System, built using Spring Boot. It provides a backend service to perform complete CRUD (Create, Read, Update, Delete) operations on employee data.

---

## Features

* **Full CRUD Functionality:** Create, read, update, and delete employees.
* **Layered Architecture:** Follows a standard Controller, Service, and Repository pattern for modularity and maintainability.
* **Database Integration:** Uses Spring Data JPA and Hibernate for efficient ORM and seamless data persistence.
* **Relational Database:** Connects to a MySQL database to store and manage employee records.

---

## Technologies Used

* **Framework:** Spring Boot
* **Data Persistence:** Spring Data JPA, Hibernate
* **Database:** MySQL
* **Language:** Java
* **Build Tool:** Maven (or Gradle)

---

## Prerequisites

Before you begin, ensure you have the following installed on your system:
* Java JDK (11 or newer)
* Maven or Gradle
* MySQL Server
* An IDE (like IntelliJ IDEA) or a text editor

---

## Setup and Installation

1.  **Clone the repository:**
    ```bash
    git clone [https://your-repository-url.git](https://your-repository-url.git)
    cd employee-management-project
    ```

2.  **Configure the database:**
    * Create a new database in MySQL:
        ```sql
        CREATE DATABASE employee_db;
        ```
    * Open the `src/main/resources/application.properties` file.
    * Update the `spring.datasource` properties with your MySQL username, password, and database name.

    ```properties
    # MySQL Database Configuration
    spring.datasource.url=jdbc:mysql://localhost:3306/employee_db
    spring.datasource.username=your_mysql_username
    spring.datasource.password=your_mysql_password
    spring.datasource.driver-class-name=com.mysql.cj.jdbc.Driver
    
    # Hibernate Configuration
    spring.jpa.hibernate.ddl-auto=update
    spring.jpa.show-sql=true
    spring.jpa.properties.hibernate.dialect=org.hibernate.dialect.MySQL8Dialect
    ```

3.  **Build and Run the application:**
    * **Using Maven:**
        ```bash
        mvn spring-boot:run
        ```
    * **Using IntelliJ IDEA:**
        * Open the project in IntelliJ.
        * Wait for the IDE to resolve all Maven/Gradle dependencies.
        * Find the main application class (e.g., `EmployeeManagementApplication.java`) and run it.

The application will start on `http://localhost:8080`.

---

## API Endpoints

Here are the primary endpoints provided by this API.

(Note: The base path might be `/api/v1` or similar depending on your configuration. This example uses `/api/employees`.)

| HTTP Method | Endpoint | Description |
| :--- | :--- | :--- |
| `GET` | `/api/employees` | Retrieves a list of all employees. |
| `GET` | `/api/employees/{id}` | Retrieves a single employee by their ID. |
| `POST` | `/api/employees` | Creates a new employee. |
| `PUT` | `/api/employees/{id}` | Updates an existing employee by their ID. |
| `DELETE` | `/api/employees/{id}` | Deletes an employee by their ID. |

### Example Request Body (`POST` / `PUT`)

```json
{
    "firstName": "John",
    "lastName": "Doe",
    "email": "john.doe@example.com",
    "position": "Software Engineer"
}
