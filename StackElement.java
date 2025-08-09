package Guvi_Task4;

import java.util.Scanner;
import java.util.Stack;

public class StackElement {
    private static Stack<Integer> stack = new Stack<>();
    private static Scanner scanner = new Scanner(System.in);

    public static void pushElement() {
        System.out.print("Enter an integer to push: ");
        try {
            int value = Integer.parseInt(scanner.nextLine());
            stack.push(value);
            System.out.println(value + " pushed to stack.");
        } catch (NumberFormatException e) {
            System.out.println("Invalid input. Please enter an integer.");
        }
    }

    public static void popElement() {
        if (stack.isEmpty()) {
            System.out.println("Stack is empty. Cannot pop.");
        } else {
            int removed = stack.pop();
            System.out.println("Popped element: " + removed);
        }
    }

    public static void checkEmpty() {
        if (stack.isEmpty()) {
            System.out.println("Stack is empty.");
        } else {
            System.out.println("Stack is not empty.");
        }
    }

    public static void main(String[] args) {
        while (true) {
            System.out.println("\n=== Stack Operations ===");
            System.out.println("1. Push element");
            System.out.println("2. Pop element");
            System.out.println("3. Check if stack is empty");
            System.out.println("4. Exit");
            System.out.print("Enter your choice: ");

            int choice;
            try {
                choice = Integer.parseInt(scanner.nextLine());
            } catch (Exception e) {
                System.out.println("Invalid choice. Enter a number between 1-4.");
                continue;
            }

            switch (choice) {
                case 1:
                    pushElement();
                    break;
                case 2:
                    popElement();
                    break;
                case 3:
                    checkEmpty();
                    break;
                case 4:
                    System.out.println("Exiting program.");
                    scanner.close();
                    return;
                default:
                    System.out.println("Invalid choice. Enter between 1-4.");
            }
        }
    }
}
