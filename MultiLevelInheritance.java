import java.util.Scanner;

// Level 1: Plate class
class Plate {
    double length, width;

    // Plate constructor
    Plate() {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter length of plate: ");
        length = scanner.nextDouble();
        System.out.print("Enter width of plate: ");
        width = scanner.nextDouble();
        System.out.println("Plate constructor called");
    }

    void display() {
        System.out.println("Plate Dimensions - Length: " + length + ", Width: " + width);
    }
}

// Level 2: Box class inherits from Plate
class Box extends Plate {
    double height;

    // Box constructor
    Box() {
        super(); // Call Plate constructor
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter height of box: ");
        height = scanner.nextDouble();
        System.out.println("Box constructor called");
    }

    @Override
    void display() {
        super.display();
        System.out.println("Box Dimensions - Height: " + height);
    }
}

// Level 3: WoodBox class inherits from Box
class WoodBox extends Box {
    double thickness;

    // WoodBox constructor
    WoodBox() {
        super(); // Call Box constructor
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter thickness of wood box: ");
        thickness = scanner.nextDouble();
        System.out.println("WoodBox constructor called");
    }

    @Override
    void display() {
        super.display();
        System.out.println("WoodBox Dimensions - Thickness: " + thickness);
    }
}

public class MultiLevelInheritance {
    public static void main(String[] args) {
        System.out.println("=== CREATING WOOD BOX OBJECT ===");
        System.out.println("(This will trigger constructors in order: Plate → Box → WoodBox)\n");

        WoodBox wb = new WoodBox();

        System.out.println("\n=== DISPLAYING ALL DIMENSIONS ===");
        wb.display();
    }
}