# Hostel Complaint Management System

Hostel Complaint Management System is a full-stack web application that simulates a seamless complaint management process in hostels. It allows students to raise complaints, track their status, and close them once resolved. Administrators can assign complaints to appropriate staff members, while staff can update progress and mark complaints as resolved.

The project was originally built as a Java console application and has been migrated into a dynamic Java Web Application using Servlets, JSP, and MySQL, demonstrating core Object-Oriented Programming (OOP) and MVC architecture concepts.
## Features

### Student Features:
* View all complaints raised by the student with color-coded statuses.
* Track complaint status, assigned staff, and progress notes.
* Close resolved complaints (only the complaining student can close).

### Admin Features:
* View all complaints from all students in a formatted, interactive table.
* Assign pending complaints to appropriate staff with department validation (e.g., cannot assign a Wi-Fi issue to an Electrical worker).
* Search complaints by ID and view all details.
* Add new staff members with department assignment.
* View all staff with ID, name, and department.
* View complaint statistics by status (Pending, Assigned, In Progress, Resolved, Closed).

### Staff Features:
* View complaints assigned specifically to the logged-in staff member.
* Update progress with notes (status changes from ASSIGNED to IN_PROGRESS).
* Mark complaints as resolved with resolution notes (status changes to RESOLVED).
* View completed complaints (resolved and closed).

### User Authentication & Security:
* Secure Login and Registration with session management.
* Role-Based Access Control (Students, Staff, and Admins cannot access each other's dashboards).
* JDBC PreparedStatements used across all queries to prevent SQL Injection.
* Auto-incrementing IDs for Students, Staff, and Complaints.

## Tech Stack
* **Frontend:** HTML5, CSS3, JSP (JavaServer Pages)
* **Backend:** Java, Java Servlets, JDBC
* **Database:** MySQL
* **Server:** Apache Tomcat (v9.0)
* **Architecture:** MVC (Model-View-Controller)

## Database Setup
Before running the project, execute these queries in MySQL Workbench:

### sql
CREATE DATABASE hostel_db;

USE hostel_db;

CREATE TABLE users ( 

    id VARCHAR(20) PRIMARY KEY, 
    
    name VARCHAR(100) NOT NULL, 
    
    phone VARCHAR(15) UNIQUE NOT NULL, 
    
    username VARCHAR(50) UNIQUE NOT NULL, 
    
    password VARCHAR(100) NOT NULL, 
    
    role ENUM('STUDENT', 'STAFF', 'ADMIN') NOT NULL, 
    
    room_number VARCHAR(10),
    
    department VARCHAR(50)
);

CREATE TABLE complaints ( 

    complaint_id VARCHAR(20) PRIMARY KEY,
    
    student_id VARCHAR(20), 
    
    title VARCHAR(100) NOT NULL, 
    
    description TEXT, 
    
    category VARCHAR(50), 
    
    status VARCHAR(20) DEFAULT 'PENDING', 
    
    assigned_staff_id VARCHAR(20), 
    
    progress_note TEXT, 
    
    FOREIGN KEY (student_id) REFERENCES users(id) 
);

## Default Login Credentials
Role	    Username	    Password	    Department

Admin	    admin	    admin123	    -

Staff	    ravi	    ravi123	        Electrical

Staff	    kumar	    kumar123	    Plumbing

Staff	    sneha	    sneha123	    Wi-Fi

Staff	    anjali	    anjali123	    Cleaning

Staff	    rahul	    rahul123	    Furniture

Student	    (Register)	    (Register)	    -

## How to Run
* Clone the repository:

   bash
git clone https://github.com/yourusername/hostel-complaint-system.git
* Import the project into Eclipse IDE (File -> Import -> Existing Projects into Workspace).

* Add the mysql-connector-j-9.x.x.jar file to the src/main/webapp/WEB-INF/lib/ folder.

* Open src/main/java/util/DBConnection.java and update the PASSWORD to your local MySQL password.

* Right-click the project -> Run As -> Run on Server (Select Apache Tomcat v9.0).

* Open your browser and navigate to: http://localhost:8080/HostelComplaintSystem/login.jsp
(Note: Replace 8080 with your specific Tomcat port number if different, e.g., 2026).

