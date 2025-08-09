package Guvi_Task4;

public class voterid1 {
	 public static void main(String[] args) {
	     try {
	         Voted v1 = new Voted(101, "Ravi", 17); 
	         v1.display();
	     } catch (InvalidVoterAgeException e) {
	         System.out.println("Exception: " + e.getMessage());
	     }

	     try {
	         Voted v2 = new Voted(102, "priya", 21);
	         v2.display();
	     } catch (InvalidVoterAgeException e) {
	         System.out.println("Exception: " + e.getMessage());
	     }
	 }
	}
