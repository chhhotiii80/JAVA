/*
import java.util.Scanner; This imports the Scanner class from the java.util package.
Scanner input = new Scanner(System.in); This creates a Scanner object named input.
System.in represents keyboard input.
String name = input.nextLine(); This reads the complete name, including spaces.
int age = input.nextInt();  This reads an integer value.
double percentage = input.nextDouble(); This reads a decimal value.
System.out.println("\nStudent Details"); \n moves the cursor to a new line.
 */
   
import java.util.Scanner;
    public class StudentInformation {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter your name: ");
        String name = input.nextLine();

        System.out.print("Enter your age: ");
        int age = input.nextInt();

        System.out.print("Enter your percentage: ");
        double percentage = input.nextDouble();

        System.out.println("\nStudent Details");
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
        System.out.println("Percentage: " + percentage);
    }
}
