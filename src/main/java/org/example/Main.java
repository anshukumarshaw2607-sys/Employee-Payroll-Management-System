package org.example;

import java.util.ArrayList;
import java.util.Scanner;



// Full-Time Employee
class FullTimeEmployee extends Employee {

    private double monthlySalary;

    public FullTimeEmployee(String name, int id, double monthlySalary) {
        super(name, id);
        setMonthlySalary(monthlySalary);
    }

    public void setMonthlySalary(double monthlySalary) {
        if (!Double.isFinite(monthlySalary) || monthlySalary <= 0) {
            throw new IllegalArgumentException("Salary must be greater than zero.");
        }

        this.monthlySalary = monthlySalary;
    }

    @Override
    public double calculateSalary() {
        return monthlySalary;
    }

    @Override
    public String getEmployeeType() {
        return "Full-Time";
    }
}

// Part-Time Employee
class PartTimeEmployee extends Employee {

    private int hoursWorked;
    private double hourlyRate;

    public PartTimeEmployee(String name, int id,
                            int hoursWorked, double hourlyRate) {
        super(name, id);
        setHoursWorked(hoursWorked);
        setHourlyRate(hourlyRate);
    }

    public void setHoursWorked(int hoursWorked) {
        if (hoursWorked <= 0) {
            throw new IllegalArgumentException("Hours must be greater than zero.");
        }

        this.hoursWorked = hoursWorked;
    }

    public void setHourlyRate(double hourlyRate) {
        if (!Double.isFinite(hourlyRate) || hourlyRate <= 0) {
            throw new IllegalArgumentException("Hourly rate must be greater than zero.");
        }

        this.hourlyRate = hourlyRate;
    }
    public int getHoursWorked() {
        return hoursWorked;
    }

    public double getHourlyRate() {
        return hourlyRate;
    }

    @Override
    public double calculateSalary() {
        return hoursWorked * hourlyRate;
    }

    @Override
    public String getEmployeeType() {
        return "Part-Time";
    }
}

// Payroll Management Class
class PayrollSystem {

    private final ArrayList<Employee> employeeList;

    public PayrollSystem() {
        employeeList = new ArrayList<>();
    }

    // Check duplicate employee ID
    public boolean isIdExists(int id) {
        for (Employee employee : employeeList) {
            if (employee.getId() == id) {
                return true;
            }
        }

        return false;
    }

    // Add Employee

    public void addEmployee(Employee employee) {

        if (isIdExists(employee.getId())) {
            System.out.println("Error: Employee ID already exists!");
            return;
        }

        // Save employee in MySQL
        EmployeeDAO dao = new EmployeeDAO();
        dao.addEmployee(employee);

        // Add employee to ArrayList
        employeeList.add(employee);

        System.out.println("Employee added successfully!");
    }


    // Display All Employees
    public void displayEmployees() {

        EmployeeDAO dao = new EmployeeDAO();

        dao.displayEmployees();
    }

    // Search Employee
    public Employee searchEmployee(int id) {

        EmployeeDAO dao = new EmployeeDAO();

        return dao.searchEmployee(id);
    }

    // Update Employee
    public void updateEmployee(int id, String newName,
                               double newSalary, int hoursWorked,
                               double hourlyRate) {

        Employee employee = searchEmployee(id);

        if (employee == null) {
            System.out.println("Employee not found!");
            return;
        }

        try {

            employee.setName(newName);

            if (employee instanceof FullTimeEmployee) {

                ((FullTimeEmployee) employee).setMonthlySalary(newSalary);

            } else if (employee instanceof PartTimeEmployee) {

                ((PartTimeEmployee) employee).setHoursWorked(hoursWorked);
                ((PartTimeEmployee) employee).setHourlyRate(hourlyRate);
            }

            // Update employee in MySQL
            EmployeeDAO dao = new EmployeeDAO();

            boolean updated = dao.updateEmployee(employee);

            if (updated) {
                System.out.println("Employee updated successfully in MySQL!");
            } else {
                System.out.println("Employee update failed in MySQL!");
            }

        } catch (IllegalArgumentException e) {

            System.out.println("Update failed: " + e.getMessage());
        }
    }

    // Remove Employee
    public void removeEmployee(int id) {

        Employee employee = searchEmployee(id);

        if (employee == null) {
            System.out.println("Employee not found!");
            return;
        }

        EmployeeDAO dao = new EmployeeDAO();

        boolean deleted = dao.deleteEmployee(id);

        if (deleted) {
            employeeList.removeIf(emp -> emp.getId() == id);

            System.out.println("Employee removed successfully from MySQL!");
        } else {
            System.out.println("Employee deletion failed!");
        }
    }

    // Calculate and Display Salary
    public void calculateEmployeeSalary(int id) {

        Employee employee = searchEmployee(id);

        if (employee == null) {
            System.out.println("Employee not found!");
            return;
        }

        SalarySlip.generate(employee);
    }
}

// Main Class
public class Main {

    private static final Scanner sc = new Scanner(System.in);

    // Read integer safely
    public static int readInt(String message) {
        while (true) {
            System.out.print(message);

            try {
                return Integer.parseInt(sc.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid whole number.");
            }
        }
    }

    // Read decimal safely
    public static double readDouble(String message) {
        while (true) {
            System.out.print(message);

            try {
                double value = Double.parseDouble(sc.nextLine().trim());

                if (!Double.isFinite(value)) {
                    System.out.println("Please enter a finite number.");
                    continue;
                }

                return value;

            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid number.");
            }
        }
    }

    // Read non-empty name
    public static String readName(String message) {
        while (true) {
            System.out.print(message);
            String name = sc.nextLine().trim();

            if (!name.isEmpty()) {
                return name;
            }

            System.out.println("Name cannot be empty.");
        }
    }

    // Add employee menu
    public static void addEmployeeMenu(PayrollSystem payroll) {

        System.out.println("\n1. Full-Time Employee");
        System.out.println("2. Part-Time Employee");

        int type = readInt("Select employee type: ");

        if (type != 1 && type != 2) {
            System.out.println("Invalid employee type!");
            return;
        }

        String name = readName("Enter employee name: ");
        int id = readInt("Enter employee ID: ");

        if (id <= 0) {
            System.out.println("Employee ID must be positive.");
            return;
        }

        if (payroll.isIdExists(id)) {
            System.out.println("Employee ID already exists!");
            return;
        }

        try {
            if (type == 1) {
                double salary = readDouble("Enter monthly salary: ");

                FullTimeEmployee employee =
                        new FullTimeEmployee(name, id, salary);

                payroll.addEmployee(employee);

            } else {
                int hours = readInt("Enter hours worked: ");
                double rate = readDouble("Enter hourly rate: ");

                PartTimeEmployee employee =
                        new PartTimeEmployee(name, id, hours, rate);

                payroll.addEmployee(employee);
            }

        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    // Main method
    public static void main(String[] args) {

        java.sql.Connection connection = DBConnection.getConnection();

        System.out.println(connection != null ? "Database Test Successful!" : "Database Test Failed!");

        PayrollSystem payroll = new PayrollSystem();

        while (true) {

            System.out.println("\n======================================");
            System.out.println("       EMPLOYEE PAYROLL SYSTEM");
            System.out.println("======================================");
            System.out.println("1. Add Employee");
            System.out.println("2. Display All Employees");
            System.out.println("3. Search Employee");
            System.out.println("4. Update Employee");
            System.out.println("5. Remove Employee");
            System.out.println("6. Calculate Salary");
            System.out.println("7. Exit");
            System.out.println("======================================");

            int choice = readInt("Enter your choice: ");

            switch (choice) {

                case 1:
                    addEmployeeMenu(payroll);
                    break;

                case 2:
                    payroll.displayEmployees();
                    break;

                case 3:
                    int searchId = readInt("Enter employee ID: ");

                    Employee employee =
                            payroll.searchEmployee(searchId);

                    if (employee != null) {
                        System.out.println("\nEmployee Found:");
                        System.out.println(employee);
                    } else {
                        System.out.println("Employee not found!");
                    }
                    break;

                case 4:
                    int updateId = readInt("Enter employee ID to update: ");

                    Employee existing = payroll.searchEmployee(updateId);

                    if (existing == null) {
                        System.out.println("Employee not found!");
                        break;
                    }

                    String newName = readName("Enter new name: ");

                    double salary = 0;
                    int hours = 0;
                    double rate = 0;

                    if (existing instanceof FullTimeEmployee) {
                        salary = readDouble("Enter new monthly salary: ");
                    } else if (existing instanceof PartTimeEmployee) {
                        hours = readInt("Enter new hours worked: ");
                        rate = readDouble("Enter new hourly rate: ");
                    }

                    payroll.updateEmployee(
                            updateId, newName, salary, hours, rate);
                    break;

                case 5:
                    int removeId = readInt("Enter employee ID to remove: ");
                    payroll.removeEmployee(removeId);
                    break;

                case 6:
                    int salaryId = readInt("Enter employee ID: ");
                    payroll.calculateEmployeeSalary(salaryId);
                    break;

                case 7:
                    System.out.println("Thank you for using Employee Payroll System!");
                    sc.close();
                    return;

                default:
                    System.out.println("Invalid choice! Please try again.");
            }
        }
    }
}
