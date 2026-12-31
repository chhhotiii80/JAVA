//BREAK immediately exits the loop
//CONTINUE skips the remaining statements in the current iteration and proceeds to the next iteration
//RETURN exits the current method 
//displayMessage() finishes the execution returns to main()


public class BranchingDemo {
    public static void main (String[] args) {

        // BREAK STATEMENT
        
        System.out.println ("BREAK EXAMPLE");

        for (int i = 1; i <= 5; i++) {
            if (i == 4) {
                break;
            }

            System.out.println(i);
        }

        // CONTINUE STATEMENT

        System.out.println ("CONTINUE EXAMPLE");

        for (int i = 1; i <= 5; i++) {
            if (i == 3) {
                continue;
            }

            System.out.println(i);
        }

        // RETURN STATEMENT

        System.out.println ("RETURN EXAMPLE");

        displayMessage();

        System.out.println ("Back in main method.");
    }

    static void displayMessage() {
        System.out.println ("Inside display Message method.");
        return;
    }
}
