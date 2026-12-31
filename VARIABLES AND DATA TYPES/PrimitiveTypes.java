/*
byte a = 10;  stores a small whole number.
short b = 1000;  stores a number larger than byte.
int c = 50000;  stores an ordinary integer.
long d = 9000000000L;  stores a very large integer.
L tells Java that the value is of type long.
float e = 12.5F;  stores a decimal value.
F tells Java that the decimal value is a float.
double f = 99.99;  stores a more precise decimal value.
char g = 'A';  stores one character.
boolean h = true;  stores either true or false.
Each println() statement prints one variable.
*/

class PrimitiveTypes
{
    public static void main (String[] args)
    {
        byte a = 10;
        short b = 1000;
        int c = 50000;
        long d = 9000000000L;
        float e = 12.5F;
        double f = 99.99;
        char g = 'A';
        boolean h = true;

        System.out.println(a);
        System.out.println(b);
        System.out.println(c);
        System.out.println(d);
        System.out.println(e);
        System.out.println(f);
        System.out.println(g);
        System.out.println(h);
    }
}