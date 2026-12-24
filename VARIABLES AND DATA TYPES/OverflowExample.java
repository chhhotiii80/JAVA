class OverflowExample {
    public static void main(String[] args) {
        int number = 2147483647;

        number = number + 1;

        System.out.println(number);
    }
}