package Guvi_Task4;

import java.util.Scanner;

public class Sunday {
    public static void main(String[] args) {
        String[] weekdays = {
            "Sunday", "Monday", "Tuesday", "Wednesday",
            "Thursday", "Friday", "Saturday"
        };

        Scanner sc = new Scanner(System.in);

        try {
            System.out.print("Enter day position (0 to 6): ");
            int index = sc.nextInt();

            System.out.println("Day at position " + index + " is: " + weekdays[index]);
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("Invalid input! Please enter a number between 0 and 6.");
        } catch (Exception e) {
            System.out.println("Invalid input! Please enter an integer.");
        } finally {
            sc.close();
        }
    }
}
