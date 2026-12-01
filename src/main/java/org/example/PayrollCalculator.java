package org.example;

import java.math.BigDecimal;
import java.math.RoundingMode;

public class PayrollCalculator {

    public static SalaryBreakdown calculate(Employee employee) {

        BigDecimal basic = BigDecimal.valueOf(
                employee.calculateSalary());

        BigDecimal hra = basic.multiply(
                new BigDecimal("0.20"));

        BigDecimal da = basic.multiply(
                new BigDecimal("0.10"));

        BigDecimal pf = basic.multiply(
                new BigDecimal("0.12"));

        BigDecimal gross = basic.add(hra).add(da);

        BigDecimal tax = gross.multiply(
                new BigDecimal("0.05"));

        return new SalaryBreakdown(
                basic.setScale(2, RoundingMode.HALF_UP),
                hra.setScale(2, RoundingMode.HALF_UP),
                da.setScale(2, RoundingMode.HALF_UP),
                pf.setScale(2, RoundingMode.HALF_UP),
                tax.setScale(2, RoundingMode.HALF_UP)
        );
    }
}

