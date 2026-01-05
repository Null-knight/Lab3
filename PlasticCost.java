import java.util.Scanner;

// Base class: 2D Shape
class Shape2D {
    double length, width;

    // Method to calculate area
    double calculateArea() {
        return length * width;
    }

    // Method to calculate cost (for 2D sheet)
    double calculateCost() {
        return calculateArea() * 40; // Rs 40 per sq ft
    }

    // Method to take dimensions
    void inputDimensions() {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter length (in ft): ");
        length = scanner.nextDouble();
        System.out.print("Enter width (in ft): ");
        width = scanner.nextDouble();
    }
}

// Derived class: 3D Box inheriting from 2D Shape
class Box3D extends Shape2D {
    double height;

    // Override inputDimensions to include height
    @Override
    void inputDimensions() {
        super.inputDimensions(); // Get length and width from parent
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter height (in ft): ");
        height = scanner.nextDouble();
    }

    // Method to calculate volume
    double calculateVolume() {
        return length * width * height;
    }

    // Override calculateCost for 3D box
    @Override
    double calculateCost() {
        return calculateVolume() * 60; // Rs 60 per cubic ft
    }
}

public class PlasticCost {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("=== PLASTIC COST CALCULATOR ===");
        System.out.println("1. 2D Sheet (Rs 40/sq ft)");
        System.out.println("2. 3D Box (Rs 60/cubic ft)");
        System.out.print("Enter choice (1 or 2): ");
        int choice = scanner.nextInt();

        if(choice == 1) {
            Shape2D sheet = new Shape2D();
            System.out.println("\n=== 2D SHEET DETAILS ===");
            sheet.inputDimensions();
            double cost = sheet.calculateCost();
            System.out.println("Area: " + sheet.calculateArea() + " sq ft");
            System.out.println("Cost: Rs " + cost);
        }
        else if(choice == 2) {
            Box3D box = new Box3D();
            System.out.println("\n=== 3D BOX DETAILS ===");
            box.inputDimensions();
            double cost = box.calculateCost();
            System.out.println("Volume: " + box.calculateVolume() + " cubic ft");
            System.out.println("Cost: Rs " + cost);
        }
        else {
            System.out.println("Invalid choice!");
        }

        scanner.close();
    }
}