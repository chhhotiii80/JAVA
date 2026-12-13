// public class main - defines a class named Main
// main() - the entry point for launching the program 
// String() args - accepts command line arguments
// System.out.println() - prints texts and moves to a new line
// {} - defines a block of code 
// ; - ends a statement


public class Main {
    public static void main(String[] args) {
        Message.printMessage();
    }
}

class Message {
    static void printMessage() {
        System.out.println("Message printed from another class.");
    }
}
