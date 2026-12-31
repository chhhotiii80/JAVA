/*
 principal stores the principal amount.
 rate stores the rate of interest.
 time stores the period in years.
 The formula used is:
Simple Interest = (Principal × Rate × Time) / 100
 */  




class SimpleInterest {
    public static void main(String[] args) {
        double principal = 5000;
        double rate = 6;
        double time = 2;

        double interest = (principal * rate * time) / 100;

        System.out.println("Simple Interest = " + interest);
    }
}