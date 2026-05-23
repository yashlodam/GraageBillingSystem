# Garage Billing System

A backend Java application for managing customer information and generating invoices for vehicle garage services.

## Project Overview

The Garage Billing System is a console-based application designed to handle customer management and invoice generation for vehicle service billing. It provides core functionality for adding customers, creating invoices, and managing service records.

## Features

- **Customer Management**: Add and manage customer information including name and phone number
- **Invoice Generation**: Create invoices for customers based on selected services and vehicle information
- **Invoice Management**: View and retrieve all generated invoices
- **Database Integration**: Uses JDBC for persistent data storage

## Project Structure

```
GraageBillingSystem/
├── src/
│   ├── module-info.java           # Module descriptor
│   ├── AppB/
│   │   └── App.java               # Main application entry point
│   ├── config/
│   │   └── Dbconfig.java          # Database configuration
│   ├── entity/
│   │   ├── Customer.java          # Customer entity model
│   │   └── Invoice.java           # Invoice entity model
│   └── service/
│       ├── BillingService.java    # Billing business logic
│       ├── CustomerService.java   # Customer operations
│       └── InvoiceService.java    # Invoice operations
└── bin/                           # Compiled class files
```

## Architecture

The application follows a **3-layer architecture**:

### 1. **Entity Layer** (`entity/`)
- `Customer`: Represents customer information
- `Invoice`: Represents invoice records

### 2. **Service Layer** (`service/`)
- `BillingService`: Orchestrates invoice creation and management
- `CustomerService`: Handles customer-related operations
- `InvoiceService`: Manages invoice data persistence

### 3. **Configuration Layer** (`config/`)
- `Dbconfig`: Database connection and configuration management

### 4. **Presentation Layer** (`AppB/`)
- `App`: Console-based user interface with menu-driven operations

## Prerequisites

- Java 11 or higher
- MySQL or compatible relational database
- JDBC drivers

## Installation & Setup

1. **Clone/Extract the project**
   ```bash
   cd GraageBillingSystem
   ```

2. **Configure Database Connection**
   - Edit `src/config/Dbconfig.java`
   - Update database URL, username, and password

3. **Compile the Project**
   ```bash
   javac -d bin src/**/*.java
   ```

4. **Run the Application**
   ```bash
   java -cp bin AppB.App
   ```

## Usage

The application presents an interactive menu with the following options:

```
1. Add Customer      - Register a new customer with name and phone
2. Generate Invoice  - Create invoice(s) for a customer's services
3. Show Invoice      - Display all generated invoices
4. Exit             - Close the application
```

### Example Workflow

1. Add a customer with their name and phone number
2. Generate an invoice by providing:
   - Customer ID
   - Vehicle ID
   - Number of services
   - Service IDs
3. View all invoices to confirm billing records

## Technologies Used

- **Language**: Java
- **Database**: SQL (JDBC)
- **IDE**: Eclipse
- **Build**: Compiled to `bin/` directory

## Database Schema

The application requires the following tables:

- **customers**: Stores customer information
- **invoices**: Stores invoice records with customer, vehicle, and service references

## Future Enhancements

- Add customer search and update functionality
- Implement service management module
- Add payment tracking
- Generate PDF invoices
- REST API endpoints for web integration
- Database migration scripts

## Error Handling

The application handles `SQLException` for database operations and provides user-friendly error messages.

## Notes

- Customer and vehicle IDs should exist in the database before generating invoices
- Service IDs must be valid and correspond to available garage services
- Invoices are created one per selected service

## License

[Add your license information here]

## Contact

For questions or support, please contact the development team.
