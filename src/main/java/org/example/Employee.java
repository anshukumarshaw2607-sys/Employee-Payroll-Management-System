
package org.example;

abstract class Employee {

    private final int id;
    private String name;

    public Employee(String name, int id) {
        setName(name);

        if (id <= 0) {
            throw new IllegalArgumentException("Employee ID must be positive.");
        }

        this.id = id;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("Name cannot be empty.");
        }

        this.name = name.trim();
    }

    public abstract double calculateSalary();

    public abstract String getEmployeeType();

    @Override
    public String toString() {
        return "ID: " + id
                + " | Name: " + name
                + " | Type: " + getEmployeeType()
                + " | Salary: Rs. " + String.format("%.2f", calculateSalary());
    }
}
