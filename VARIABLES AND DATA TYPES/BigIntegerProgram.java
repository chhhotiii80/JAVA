import java.math.BigInteger;

class BigIntegerProgram {
    public static void main(String[] args) {
        BigInteger number1 =
            new BigInteger("999999999999999999999");

        BigInteger number2 =
            new BigInteger("2");

        BigInteger result = number1.multiply(number2);

        System.out.println(result);
    }
}