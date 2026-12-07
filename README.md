# Railway Parcel Management System

## Project Overview
The Railway Parcel Management System is a Core Java console-based application designed to manage railway parcel bookings and deliveries. It allows users to register customers, book parcels, track parcel details, update delivery status and current location, view all parcels, and cancel bookings.

## Features

1. **Create Customer** – Register customers with customer ID, name, phone number, and address.
2. **Book Parcel** – Book Normal and Express parcels by entering sender ID, receiver ID, weight, distance, source station, and destination station.
3. **Track Parcel** – Track parcels using parcel ID and view tracking ID, sender, receiver, source, destination, current location, and delivery status.
4. **Update Delivery Status** – Update the parcel's delivery status and current location.
5. **View All Parcels** – Display all available parcel bookings.
6. **Cancel Parcel** – Cancel parcel bookings. Delivered parcels cannot be cancelled.
7. **Exit** – Exit the application.

## Technologies Used
- Java
- Eclipse IDE
- Java Collections Framework
- Scanner Class

## Java Concepts Used
- Object-Oriented Programming (OOP)
- Classes and Objects
- Inheritance
- Abstraction
- Method Overriding
- Encapsulation
- Constructors
- LinkedHashMap
- Exception Handling
- Custom Exceptions

## Project Structure

```text
RailwayParcelManagementSystem
│
└── src
    └── com.rpms
        ├── Test.java
        ├── Customer.java
        ├── Parcel.java
        ├── NormalParcel.java
        ├── ExpressParcel.java
        ├── ParcelService.java
        └── InvalidParcelException.java
```

## Parcel Types and Charges

### Normal Parcel
Charges = (Weight × 5) + (Distance × 1)

### Express Parcel
Charges = (Weight × 8) + (Distance × 2)

## How to Run the Project

1. Clone or download this repository.
2. Open Eclipse IDE.
3. Import the project into Eclipse.
4. Open `Test.java`.
5. Run the program as a Java Application.
6. Select the required option from the console menu.

## Sample Tracking Details

```text
Tracking ID: RPMS123
Parcel ID: 123
Sender: Pravallika
Receiver: Rahul
Source Station: Guntur
Destination Station: Vizag
Current Location: Vijayawada
Status: In Transit
```

## Future Enhancements
- Store customer and parcel details in a database.
- Add date and time to parcel tracking updates.
- Generate unique tracking IDs.
- Add a graphical user interface.
- Implement login and authentication.

## Author
Pravallika Yalavarthi

---

**Project Title:** Railway Parcel Management System  
**Project Type:** Core Java Console-Based Application
