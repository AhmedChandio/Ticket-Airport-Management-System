# Ticket Airport Management System

A Java console application for managing airport flight tickets, built as a data structures project. Passengers register, book tickets on pre-loaded flights, and get seats allocated automatically — with waitlists, cancellations, and priority boarding.

## Features
- Register, update, delete and search passengers
- View and search pre-loaded flights, and sort flights by departure time or price
- Book, cancel, update and search tickets
- Automatic seat allocation per flight, with VIP, standard and overflow waitlists when a flight is full
- Waitlist promotion when a ticket is cancelled
- Priority boarding order using a min heap
- Reports: passengers sorted by name or ID, tickets sorted by booking date

## Data Structures Used
- Singly linked list — flights storage
- Doubly linked list — passenger storage
- Circular linked list — ticket storage
- Binary search tree — flight and ticket indexes
- AVL tree — passenger index
- Circular array queue — seat allocation per flight
- Linked queue and priority queues — standard, VIP and overflow waitlists
- Min heap — boarding priority
- Merge sort, quick sort and insertion sort — reports

## How to Run

### Requirements
- Java JDK 8 or higher
- No external libraries needed

### Steps
1. Compile the file:
   javac AirportTicketManagementSystem.java
2. Run the program:
   java AirportTicketManagementSystem
