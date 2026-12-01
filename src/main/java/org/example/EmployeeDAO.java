
package org.example;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.sql.Statement;
import java.sql.ResultSet;
import java.sql.Types;

public class EmployeeDAO {

    public void addEmployee(Employee employee) {

        String sql = "INSERT INTO employees " +
                "(id, name, employee_type, basic_salary, hours_worked, hourly_rate) " +
                "VALUES (?, ?, ?, ?, ?, ?)";

        try (Connection connection = DBConnection.getConnection()) {

            if (connection == null) {
                System.out.println("Database connection unavailable.");
                return;
            }

            try (PreparedStatement statement = connection.prepareStatement(sql)) {

                statement.setInt(1, employee.getId());
                statement.setString(2, employee.getName());
                statement.setString(3, employee.getEmployeeType());
                statement.setDouble(4, employee.calculateSalary());

                if (employee instanceof PartTimeEmployee) {

                    PartTimeEmployee partTime = (PartTimeEmployee) employee;

                    statement.setInt(5, partTime.getHoursWorked());
                    statement.setDouble(6, partTime.getHourlyRate());

                } else {

                    statement.setNull(5, Types.INTEGER);
                    statement.setNull(6, Types.DECIMAL);
                }

                int rows = statement.executeUpdate();

                if (rows > 0) {
                    System.out.println("Employee saved successfully in MySQL!");
                }
            }

        } catch (SQLException e) {
            System.out.println("Error saving employee: " + e.getMessage());
        }
    }

    public void displayEmployees() {

        String sql = "SELECT * FROM employees";

        try (Connection connection = DBConnection.getConnection()) {

            if (connection == null) {
                System.out.println("Database connection unavailable.");
                return;
            }

            try (Statement statement = connection.createStatement();
                 ResultSet result = statement.executeQuery(sql)) {

                System.out.println("\n========== EMPLOYEE RECORDS FROM MYSQL ==========");

                while (result.next()) {

                    System.out.println("ID: " + result.getInt("id"));
                    System.out.println("Name: " + result.getString("name"));
                    System.out.println("Type: " + result.getString("employee_type"));
                    System.out.println("Basic Salary: Rs. " + result.getDouble("basic_salary"));

                    System.out.println("--------------------------------------");
                }
            }

        } catch (SQLException e) {
            System.out.println("Error fetching employees: " + e.getMessage());
        }
    }
    public Employee searchEmployee(int id) {

        String sql = "SELECT * FROM employees WHERE id = ?";

        try (Connection connection = DBConnection.getConnection()) {

            if (connection == null) {
                System.out.println("Database connection unavailable.");
                return null;
            }

            try (PreparedStatement statement = connection.prepareStatement(sql)) {

                statement.setInt(1, id);

                try (ResultSet result = statement.executeQuery()) {

                    if (result.next()) {

                        String name = result.getString("name");
                        String type = result.getString("employee_type");

                        if (type.equalsIgnoreCase("Full-Time")) {

                            double salary = result.getDouble("basic_salary");

                            return new FullTimeEmployee(name, id, salary);

                        } else if (type.equalsIgnoreCase("Part-Time")) {

                            int hours = result.getInt("hours_worked");
                            double rate = result.getDouble("hourly_rate");

                            return new PartTimeEmployee(name, id, hours, rate);
                        }
                    }
                }
            }

        } catch (SQLException e) {
            System.out.println("Error searching employee: " + e.getMessage());
        }

        return null;
    }

    public boolean updateEmployee(Employee employee) {

        String sql = "UPDATE employees SET name = ?, employee_type = ?, " +
                "basic_salary = ?, hours_worked = ?, hourly_rate = ? WHERE id = ?";

        try (Connection connection = DBConnection.getConnection()) {

            if (connection == null) {
                System.out.println("Database connection unavailable.");
                return false;
            }

            try (PreparedStatement statement = connection.prepareStatement(sql)) {

                statement.setString(1, employee.getName());
                statement.setString(2, employee.getEmployeeType());
                statement.setDouble(3, employee.calculateSalary());

                if (employee instanceof PartTimeEmployee) {

                    PartTimeEmployee partTime = (PartTimeEmployee) employee;

                    statement.setInt(4, partTime.getHoursWorked());
                    statement.setDouble(5, partTime.getHourlyRate());

                } else {

                    statement.setNull(4, Types.INTEGER);
                    statement.setNull(5, Types.DECIMAL);
                }

                statement.setInt(6, employee.getId());

                int rows = statement.executeUpdate();

                return rows > 0;
            }

        } catch (SQLException e) {

            System.out.println("Error updating employee: " + e.getMessage());
            return false;
        }
    }
    public boolean deleteEmployee(int id) {

        String sql = "DELETE FROM employees WHERE id = ?";

        try (Connection connection = DBConnection.getConnection()) {

            if (connection == null) {
                System.out.println("Database connection unavailable.");
                return false;
            }

            try (PreparedStatement statement = connection.prepareStatement(sql)) {

                statement.setInt(1, id);

                int rows = statement.executeUpdate();

                return rows > 0;
            }

        } catch (SQLException e) {

            System.out.println("Error deleting employee: " + e.getMessage());
            return false;
        }
    }
}
