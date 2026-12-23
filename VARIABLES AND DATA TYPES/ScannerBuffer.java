import java.util.Scanner;

class ScannerBuffer {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter your age: ");
        int age = input.nextInt();

        input.nextLine();

        System.out.print("Enter your full name: ");
        String name = input.nextLine();

        System.out.println(name + " is " + age + " years old.");
    }
}