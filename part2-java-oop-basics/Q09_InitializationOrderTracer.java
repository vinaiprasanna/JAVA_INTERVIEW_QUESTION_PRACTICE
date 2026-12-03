// Q9. Initialization Order Tracer
public class Q09_InitializationOrderTracer {

    // --- Part A: Broken design (constructor calls overridden method) ---
    static class Vehicle {
        static {
            System.out.println("[1] Vehicle static block");
        }

        {
            System.out.println("[3] Vehicle instance block");
        }

        Vehicle(String type) {
            System.out.println("[4] Vehicle(String) constructor: type = " + type);
            // Dangerous: calling an overridable method from a parent constructor!
            describe();
        }

        void describe() {
            System.out.println("    Vehicle.describe()");
        }
    }

    static class Car extends Vehicle {
        private int doors = 4; // Not initialized yet when super() runs!

        static {
            System.out.println("[2] Car static block");
        }

        {
            System.out.println("[5] Car instance block (doors is now " + doors + ")");
        }

        Car() {
            this(4);
            System.out.println("[7] Car() no-arg constructor finished");
        }

        Car(int doors) {
            super("Generic");
            System.out.println("[6] Car(int) constructor setting doors = " + doors);
            this.doors = doors;
        }

        @Override
        void describe() {
            // On the call from Vehicle's constructor, Car's fields are still default (0)!
            System.out.println("    Car.describe() -> doors = " + doors);
        }
    }

    // --- Part B: Refactored design (safe initialization) ---
    static class SafeVehicle {
        private final String type;

        SafeVehicle(String type) {
            this.type = type;
            describeVehicle(); // private/final method, cannot be overridden
        }

        private void describeVehicle() {
            System.out.println("    SafeVehicle initialized: type = " + type);
        }

        void describe() {
            describeVehicle();
        }
    }

    static class SafeCar extends SafeVehicle {
        private final int doors;

        SafeCar() {
            this(4);
        }

        SafeCar(int doors) {
            super("Generic");
            this.doors = doors;
        }

        @Override
        void describe() {
            System.out.println("    SafeCar.describe() -> doors = " + doors);
        }
    }

    public static void main(String[] args) {
        System.out.println("=== First new Car() ===");
        Car c1 = new Car();
        c1.describe(); // Now doors = 4

        System.out.println("\n=== Second new Car() (static blocks do NOT re-run) ===");
        Car c2 = new Car();
        c2.describe();

        /*
         * Exact Order on first new Car():
         * 1. Vehicle static block (parent class loaded first)
         * 2. Car static block (child class loaded next)
         * 3. Vehicle instance block
         * 4. Vehicle(String) constructor -> calls overridden Car.describe() while doors == 0!
         * 5. Car field initializers (doors = 4) & Car instance block
         * 6. Car(int) constructor body
         * 7. Car() no-arg constructor body
         */

        System.out.println("\n=== Refactored SafeCar ===");
        SafeCar sc = new SafeCar();
        sc.describe();
    }
}
