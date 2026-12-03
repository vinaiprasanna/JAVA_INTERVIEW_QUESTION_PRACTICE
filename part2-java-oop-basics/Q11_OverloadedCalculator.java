// Q11. Overloaded Calculator
public class Q11_OverloadedCalculator {

    static class Calculator {

        int add(int a, int b) {
            System.out.println("-> Called add(int, int)");
            return a + b;
        }

        double add(double a, double b) {
            System.out.println("-> Called add(double, double)");
            return a + b;
        }

        double add(int a, double b) {
            System.out.println("-> Called add(int, double)");
            return a + b;
        }

        int add(int a, int b, int c) {
            System.out.println("-> Called add(int, int, int)");
            return a + b + c;
        }

        int add(int... nums) {
            System.out.println("-> Called add(int...)");
            int sum = 0;
            for (int n : nums) {
                sum += n;
            }
            return sum;
        }

        double area(double radius) {
            System.out.println("-> Called area(double) [Circle]");
            return Math.PI * radius * radius;
        }

        double area(double length, double width) {
            System.out.println("-> Called area(double, double) [Rectangle]");
            return length * width;
        }

        double area(double base, double height, boolean isTriangle) {
            System.out.println("-> Called area(double, double, boolean) [Triangle]");
            return isTriangle ? 0.5 * base * height : base * height;
        }
    }

    public static void main(String[] args) {
        Calculator calc = new Calculator();

        System.out.println("Result: " + calc.add(3, 4));
        System.out.println("Result: " + calc.add(2.5, 3.5));
        System.out.println("Result: " + calc.add(5, 2.5));
        System.out.println("Result: " + calc.add(1, 2, 3));
        System.out.println("Result: " + calc.add(1, 2, 3, 4, 5));

        // Tricky calls:
        // 5 is int, 10L is long -> long widens to double, so add(int, double) is chosen
        System.out.println("Result: " + calc.add(5, 10L));

        // 'a' is char -> widens to int (97), 1 is int -> add(int, int) is chosen
        System.out.println("Result: " + calc.add('a', 1));

        // 0 args -> only varargs add(int...) matches
        System.out.println("Result: " + calc.add());

        System.out.println("\n--- Area Methods ---");
        System.out.printf("Circle area:    %.2f%n", calc.area(5.0));
        System.out.printf("Rectangle area: %.2f%n", calc.area(4.0, 6.0));
        System.out.printf("Triangle area:  %.2f%n", calc.area(4.0, 6.0, true));
    }
}
