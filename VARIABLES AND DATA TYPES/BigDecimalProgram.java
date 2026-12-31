/*
import java.math.BigDecimal; This imports the BigDecimal class.
BigDecimal amount1 = new BigDecimal("0.1"); This creates a precise decimal value.
BigDecimal amount2 = new BigDecimal("0.2"); This creates another precise decimal value.
amount1.add(amount2) This adds the two BigDecimal values.
BigDecimal uses methods instead of normal arithmetic operators.
It is useful for money and financial calculations where exact decimal results are important.
 */

import java.math.BigDecimal;

class BigDecimalProgram {
    public static void main (String[] args) {
        BigDecimal amount1 = new BigDecimal ("0.1");
        BigDecimal amount2 = new BigDecimal ("0.2");

        BigDecimal total = amount1.add (amount2);

        System.out.println (total);
    
    }
}