// Base class: Fruit
class Fruit {
    // show() method in Fruit class
    void show() {
        System.out.println("This is a Fruit");
    }
}

// Derived class: Banana
class Banana extends Fruit {
    // Override show() method
    @Override
    void show() {
        System.out.println("This is a Banana - Yellow in color");
    }
}

// Derived class: Cherry
class Cherry extends Fruit {
    // Override show() method
    @Override
    void show() {
        System.out.println("This is a Cherry - Red in color");
    }
}

public class FruitDemo {
    public static void main(String[] args) {
        System.out.println("=== FRUIT HIERARCHY DEMO ===\n");

        // Create objects
        Fruit fruit = new Fruit();
        Banana banana = new Banana();
        Cherry cherry = new Cherry();

        // Call show() methods
        System.out.println("1. Calling Fruit's show():");
        fruit.show();

        System.out.println("\n2. Calling Banana's show():");
        banana.show();

        System.out.println("\n3. Calling Cherry's show():");
        cherry.show();

        // Polymorphism example
        System.out.println("\n=== POLYMORPHISM EXAMPLE ===");
        Fruit f1 = new Banana();
        Fruit f2 = new Cherry();

        System.out.println("\nFruit reference pointing to Banana object:");
        f1.show();

        System.out.println("\nFruit reference pointing to Cherry object:");
        f2.show();
    }
}