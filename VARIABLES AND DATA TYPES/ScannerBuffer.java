/*
int age = input.nextInt(); This reads the integer age, but it does not consume the Enter key pressed after the number.
input.nextLine(); This consumes the leftover newline character.
String name = input.nextLine(); This reads the complete name, including spaces.
Without the extra input.nextLine();, Java may read an empty line instead of the name.
 */






import java.util.Scanner;

class ScannerBuffer {
    public static void main (String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print ("Enter your age: ");
        int age = input.nextInt();

        input.nextLine();

        System.out.print ("Enter your full name: ");
        String name = input.nextLine();

        System.out.println (name + " is " + age + " years old.");
    }
}