import java.util.Scanner;

class Parent {
    void displayParent() {
        System.out.println("This is the Parent class method.");
    }
}

class ChildSingle extends Parent {
    void displayChild() {
        System.out.println("This is the Child class method.");
    }
}

class GrandParent {
    void displayGrandParent() {
        System.out.println("This is the GrandParent class method.");
    }
}

class ParentMulti extends GrandParent {
    void displayParent() {
        System.out.println("This is the Parent class method.");
    }
}

class ChildMulti extends ParentMulti {
    void displayChild() {
        System.out.println("This is the Child class method.");
    }
}

public class InheritanceDemo {
    
    private static Scanner sc;

    public static void main(String[] args) {
        sc = new Scanner(System.in);

        System.out.println("Choose Inheritance Type:");
        System.out.println("1. Single Inheritance");
        System.out.println("2. Multilevel Inheritance");
        System.out.print("Enter your choice (1 or 2): ");
        int choice = sc.nextInt();

        switch(choice) {
            case 1 -> {
                System.out.println("\n=== Single Inheritance ===");
                ChildSingle obj1 = new ChildSingle();
                obj1.displayParent();
                obj1.displayChild();
            }

            case 2 -> {
                System.out.println("\n=== Multilevel Inheritance ===");
                ChildMulti obj2 = new ChildMulti();
                obj2.displayGrandParent();
                obj2.displayParent();
                obj2.displayChild();
            }

            default -> System.out.println("Invalid choice!");
        }
        sc.close();
    }
}
