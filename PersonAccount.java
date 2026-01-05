import java.util.Scanner;

// Base class: Account
class Account {
    int acc_no;
    double balance;

    // Method to take input
    void input() {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter Account Number: ");
        acc_no = scanner.nextInt();
        System.out.print("Enter Balance: ");
        balance = scanner.nextDouble();
    }

    // Method to display details
    void disp() {
        System.out.println("Account Number: " + acc_no);
        System.out.println("Balance: Rs " + balance);
    }
}

// Derived class: Person
class Person extends Account {
    String name;
    String aadhar_no;

    // Override input() method
    @Override
    void input() {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter Name: ");
        name = scanner.nextLine();
        System.out.print("Enter Aadhar Number: ");
        aadhar_no = scanner.nextLine();
        super.input(); // Call Account's input()
    }

    // Override disp() method
    @Override
    void disp() {
        System.out.println("\n=== PERSON DETAILS ===");
        System.out.println("Name: " + name);
        System.out.println("Aadhar Number: " + aadhar_no);
        super.disp(); // Call Account's disp()
        System.out.println("=====================");
    }
}

public class PersonAccount {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter number of persons (max 3): ");
        int n = scanner.nextInt();
        scanner.nextLine(); // Consume newline

        // Validate input
        if(n > 3 || n < 1) {
            System.out.println("Please enter between 1 and 3 persons.");
            return;
        }

        // Create array of Person objects
        Person[] persons = new Person[n];

        // Input details for each person
        for(int i = 0; i < n; i++) {
            System.out.println("\n=== Enter details for Person " + (i+1) + " ===");
            persons[i] = new Person();
            persons[i].input();
        }

        // Display details for each person
        System.out.println("\n\n=== DISPLAYING ALL PERSON DETAILS ===");
        for(int i = 0; i < n; i++) {
            persons[i].disp();
        }

        scanner.close();
    }
}