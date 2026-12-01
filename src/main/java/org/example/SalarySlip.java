
package org.example;

public class SalarySlip {

    public static void generate(Employee employee) {

        SalaryBreakdown s =
                PayrollCalculator.calculate(employee);

        System.out.println("\n========== SALARY SLIP ==========");

        System.out.println("Employee Name: " + employee.getName());
        System.out.println("Employee ID: " + employee.getId());

        System.out.println("---------------------------------");

        System.out.printf("Basic Salary: Rs. %.2f%n", s.getBasicSalary());
        System.out.printf("HRA: Rs. %.2f%n", s.getHra());
        System.out.printf("DA: Rs. %.2f%n", s.getDa());

        System.out.println("---------------------------------");

        System.out.printf("Gross Salary: Rs. %.2f%n", s.getGrossSalary());

        System.out.println("---------------------------------");

        System.out.printf("PF: Rs. %.2f%n", s.getPf());
        System.out.printf("Tax: Rs. %.2f%n", s.getTax());

        System.out.println("---------------------------------");

        System.out.printf("NET SALARY: Rs. %.2f%n", s.getNetSalary());

        System.out.println("=================================");
    }
}
