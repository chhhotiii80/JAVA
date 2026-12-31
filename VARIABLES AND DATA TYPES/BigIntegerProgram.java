/*
import java.math.BigInteger; This imports the BigInteger class.
BigInteger number1 = new BigInteger("999999999999999999999"); This creates a very large integer.
The number is written inside quotation marks because BigInteger receives the value as a string.
BigInteger number2 = new BigInteger("2"); This creates another BigInteger.
number1.multiply(number2) This multiplies the two large numbers.
Important: BigInteger does not use the normal * operator. It uses methods such as:
add()
subtract()
multiply()
divide()
 */




import java.math.BigInteger;

class BigIntegerProgram {
    public static void main (String[] args) {
        BigInteger number1 =
            new BigInteger ("999999999999999999999");

        BigInteger number2 =
            new BigInteger ("2");

        BigInteger result = number1.multiply (number2);

        System.out.println (result);
    }
}