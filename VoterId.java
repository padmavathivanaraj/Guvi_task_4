package Guvi_Task4;

class InvalidVoterAgeException extends Exception {
 public InvalidVoterAgeException(String message) {
     super(message);
 }
}

class MinorVoterException extends RuntimeException {
 public MinorVoterException(String message) {
     super(message);
 }
}

class Voted {
 int voterId;
 String name;
 int age;

 public Voted(int voterId, String name, int age) throws InvalidVoterAgeException {
     if (age < 18) {
         throw new InvalidVoterAgeException("invalid age for voter");
     }

     this.voterId = voterId;
     this.name = name;
     this.age = age;
 }

 public void display() {
     System.out.println("Voter ID : " + voterId);
     System.out.println("Name     : " + name);
     System.out.println("Age      : " + age);
 }
}

