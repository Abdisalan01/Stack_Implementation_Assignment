// StackMain.java
// This file tests the StringStack class with a simple menu.

import java.util.Scanner;

public class StackMain {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter stack size: ");
        int size = input.nextInt();
        input.nextLine(); // clear buffer

        StringStack stack = new StringStack(size);

        int choice;
        do {
            System.out.println("\n--- STACK MENU ---");
            System.out.println("1. Push (Add item)");
            System.out.println("2. Pop (Remove item)");
            System.out.println("3. Peek (View top item)");
            System.out.println("4. Display all items");
            System.out.println("5. Exit");
            System.out.print("Enter your choice: ");
            choice = input.nextInt();
            input.nextLine(); // clear buffer

            switch (choice) {
                case 1:
                    System.out.print("Enter a word to push: ");
                    String value = input.nextLine();
                    stack.push(value);
                    break;
                case 2:
                    stack.pop();
                    break;
                case 3:
                    String topValue = stack.peek();
                    if (topValue != null) {
                        System.out.println("Top element is: " + topValue);
                    }
                    break;
                case 4:
                    stack.display();
                    break;
                case 5:
                    System.out.println("Exiting... Goodbye!");
                    break;
                default:
                    System.out.println("Invalid choice. Please try again.");
            }

        } while (choice != 5);

        input.close();
    }
}
