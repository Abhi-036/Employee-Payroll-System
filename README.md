# Employee Payroll Management System

A comprehensive Java-based employee payroll management system using MongoDB for data persistence. This student project demonstrates modern database integration, object-oriented design patterns, and practical payroll calculations.

## Features

### Employee Management
- Add new employees with detailed information
- View employee profiles and details
- Update employee information (salary, position, department)
- Deactivate employees (soft delete)
- View all employees with filtering by department
- Track employee statistics

### Payroll Processing
- Process monthly payroll for employees
- Automatic salary calculations with overtime support
- Tax calculations based on income slabs
- Insurance deductions (5% of gross salary)
- Custom deductions support
- Track payroll status (Pending, Approved, Rejected)
- Approve/reject payroll entries

### Reporting
- Monthly payroll reports with totals
- Employee payroll history
- Employee statistics dashboard
- Detailed payroll breakdowns

## Project Structure

```
employee-payroll-system/
├── src/main/java/
│   └── com/payroll/
│       ├── config/
│       │   └── MongoDBConfig.java          # MongoDB connection configuration
│       ├── model/
│       │   ├── Employee.java               # Employee entity model
│       │   └── Payroll.java                # Payroll entity model
│       ├── dao/
│       │   ├── EmployeeDAO.java            # Employee data access object
│       │   └── PayrollDAO.java             # Payroll data access object
│       ├── service/
│       │   ├── EmployeeService.java        # Employee business logic
│       │   ├── PayrollService.java         # Payroll business logic
│       │   └── PayrollCalculationService.java # Salary calculation logic
│       ├── ui/
│       │   └── PayrollApplication.java     # User interface menu system
│       └── Main.java                       # Application entry point
├── pom.xml                                 # Maven configuration
└── README.md                               # Documentation
```

## Technology Stack

- **Language**: Java 11+
- **Database**: MongoDB
- **Build Tool**: Maven
- **Dependencies**:
  - MongoDB Java Driver 3.12.10
  - Gson 2.8.9 (JSON processing)
  - Lombok 1.18.30 (optional, for boilerplate reduction)

## Prerequisites

- Java Development Kit (JDK) 11 or higher
- MongoDB Server (local or remote)
- Maven 3.6 or higher

## Installation & Setup

### 1. Install MongoDB

**On Windows:**
```bash
# Download and install from https://www.mongodb.com/try/download/community
# Run MongoDB service
```

**On macOS:**
```bash
brew tap mongodb/brew
brew install mongodb-community
brew services start mongodb-community
```

**On Linux:**
```bash
sudo apt-get install -y mongodb
sudo systemctl start mongod
```

### 2. Clone/Download Project

```bash
cd employee-payroll-system
```

### 3. Build Project

```bash
mvn clean install
```

### 4. Run Application

```bash
mvn exec:java -Dexec.mainClass="com.payroll.Main"
```

Or compile and run:
```bash
mvn compile
mvn exec:java -Dexec.mainClass="com.payroll.Main"
```

## Configuration

### MongoDB Connection

Edit `src/main/java/com/payroll/config/MongoDBConfig.java`:

```java
private static final String CONNECTION_STRING = "mongodb://localhost:27017";
private static final String DATABASE_NAME = "payroll_db";
```

- **CONNECTION_STRING**: MongoDB connection URL (default: localhost:27017)
- **DATABASE_NAME**: Database name (default: payroll_db)

## Usage Guide

### Main Menu Options

1. **Employee Management**
   - Add Employee: Register new employees
   - View Employee Details: Check specific employee information
   - View All Employees: List all employees with statistics
   - Update Employee: Modify employee information
   - Deactivate Employee: Disable employee account

2. **Payroll Processing**
   - Process Payroll: Calculate salary for a specific month
   - View Payroll Details: Check salary breakdown
   - Approve Payroll: Approve pending payroll
   - View Employee Payroll History: Check historical payroll records

3. **Reports**
   - Monthly Payroll Report: Generate payroll summary for a month
   - Employee Statistics: View total and active employee counts

### Example Workflow

1. Start the application
2. Add employees (Employee Management → Add Employee)
3. Process payroll for each employee (Payroll Processing → Process Payroll)
4. View payroll details and approve
5. Generate monthly reports (Reports → Monthly Payroll Report)

## Payroll Calculation Details

### Salary Components

- **Base Salary**: Monthly salary (160 hours/month standard)
- **Gross Salary**: Base salary + Overtime
- **Tax Deduction**: Progressive tax system
- **Insurance**: 5% of gross salary
- **Other Deductions**: Custom deductions
- **Net Salary**: Gross - All Deductions

### Tax Calculation

```
0 - 10,000:        0%
10,001 - 30,000:   5%
30,001 - 60,000:   10%
60,001+:           12%
```

### Overtime

- Regular hours: Up to 160 hours/month at standard rate
- Overtime: Hours beyond 160 at 1.5x multiplier

## Database Schema

### Employees Collection
```json
{
  "_id": ObjectId,
  "employeeId": String,
  "name": String,
  "position": String,
  "department": String,
  "baseSalary": Double,
  "hourlyRate": Double,
  "dateOfJoining": String (ISO Date),
  "email": String,
  "phoneNumber": String,
  "active": Boolean
}
```

### Payrolls Collection
```json
{
  "_id": ObjectId,
  "employeeId": String,
  "payrollMonth": String (YYYY-MM),
  "baseSalary": Double,
  "hoursWorked": Double,
  "grossSalary": Double,
  "taxDeduction": Double,
  "insuranceDeduction": Double,
  "otherDeductions": Double,
  "netSalary": Double,
  "paymentDate": String (ISO Date),
  "status": String (PENDING, APPROVED, REJECTED)
}
```

## Key Classes & Methods

### EmployeeDAO
- `addEmployee()`: Insert new employee
- `getEmployeeById()`: Retrieve employee by ID
- `getAllEmployees()`: Fetch all employees
- `updateEmployee()`: Update employee details
- `deleteEmployee()`: Remove employee
- `getActiveEmployeeCount()`: Count active employees

### PayrollDAO
- `addPayroll()`: Create payroll record
- `getPayrollByEmployeeAndMonth()`: Get specific payroll
- `getPayrollsByEmployee()`: Retrieve employee history
- `updatePayroll()`: Modify payroll details
- `getTotalPayrollAmount()`: Calculate monthly total

### PayrollCalculationService
- `calculatePayroll()`: Compute salary components
- `calculateBonus()`: Calculate based on years of service
- `calculateProvidentFund()`: PF calculation (12% of salary)
- `calculateTax()`: Compute tax based on income slabs

## Error Handling

The application includes comprehensive error handling for:
- Invalid user inputs
- Database connection issues
- Null references
- Date/time parsing errors
- Number format exceptions

## Future Enhancements

- Employee performance ratings
- Bonus and incentive calculations
- Attendance tracking
- Leave management
- PDF payslip generation
- Email notifications
- User authentication and authorization
- Batch payroll processing
- Advanced reporting and analytics

## Troubleshooting

### MongoDB Connection Error
- Ensure MongoDB server is running
- Check connection string in MongoDBConfig.java
- Verify MongoDB is listening on port 27017

### Java Version Error
- Ensure JDK 11+ is installed
- Check Maven configuration for correct compiler version

### Build Issues
```bash
# Clean build
mvn clean
mvn install

# Force update dependencies
mvn clean install -U
```

## Notes

- This is a student project for learning purposes
- All data is persisted in MongoDB
- No user authentication is implemented (can be added)
- The application uses console-based UI
- Dates are stored as ISO format strings in MongoDB

## License

This project is provided for educational purposes.

## Support

For issues or questions, refer to the code comments and this README documentation.

## run

cd "C:\Users\ABHISEK\Downloads\JAVA Project"
mvn clean install
mvn exec:java -Dexec.mainClass="com.payroll.Main"

