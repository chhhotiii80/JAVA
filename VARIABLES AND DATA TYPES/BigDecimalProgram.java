import java.math.BigDecimal;

class BigDecimalProgram {
    public static void main(String[] args) {
        BigDecimal amount1 = new BigDecimal("0.1");
        BigDecimal amount2 = new BigDecimal("0.2");

        BigDecimal total = amount1.add(amount2);

        System.out.println(total);
    }
}