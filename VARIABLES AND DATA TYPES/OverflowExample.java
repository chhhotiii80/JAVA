/*
int number = 2147483647; This is the maximum value that an int can store.
number = number + 1;
The program tries to store a value greater than the maximum int range.
Because an int cannot store that value, it wraps around to the minimum int value.
Output -2147483648 This situation is called integer overflow.
 */


class OverflowExample {
    public static void main (String[] args) {
        int number = 2147483647;

        number = number + 1;

        System.out.println (number);
    }
}