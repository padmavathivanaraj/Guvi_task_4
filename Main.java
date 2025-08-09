package Guvi_Task4;

public class Main {
    public static void main(String[] args) {
        try {
            Student s1 = new Student(101, "Ramesh Kumar", 18, "CS");
            s1.display();

            Student s2 = new Student(102, "priya123", 20, "ECE"); 
        } 
        catch (AgeNotWithinRangeException | NameNotValidException e) 
        {
            System.out.println("Exception: " + e.getMessage());
        }

        try {
            Student s3 = new Student(103, "vignesh", 22, "IT"); 
        } catch (AgeNotWithinRangeException | NameNotValidException e) {
            System.out.println("Exception: " + e.getMessage());
        }
    }
}
