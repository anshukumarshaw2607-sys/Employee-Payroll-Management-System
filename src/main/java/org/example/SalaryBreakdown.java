package org.example;

import java.math.BigDecimal;

public class SalaryBreakdown {

        private final BigDecimal basicSalary;
        private final BigDecimal hra;
        private final BigDecimal da;
        private final BigDecimal pf;
        private final BigDecimal tax;
        private final BigDecimal grossSalary;
        private final BigDecimal netSalary;

        public SalaryBreakdown(BigDecimal basicSalary,
                               BigDecimal hra,
                               BigDecimal da,
                               BigDecimal pf,
                               BigDecimal tax) {

            this.basicSalary = basicSalary;
            this.hra = hra;
            this.da = da;
            this.pf = pf;
            this.tax = tax;

            this.grossSalary = basicSalary.add(hra).add(da);

            this.netSalary = grossSalary.subtract(pf).subtract(tax);
        }

        public BigDecimal getBasicSalary() {
            return basicSalary;
        }

        public BigDecimal getHra() {
            return hra;
        }

        public BigDecimal getDa() {
            return da;
        }

        public BigDecimal getPf() {
            return pf;
        }

        public BigDecimal getTax() {
            return tax;
        }

        public BigDecimal getGrossSalary() {
            return grossSalary;
        }

        public BigDecimal getNetSalary() {
            return netSalary;
        }
    }


