// Q14. Overloading Meets Inheritance
public class Q14_OverloadingMeetsInheritance {

    // --- Broken Version (relies on method overloading in Renderer) ---
    static class Shape {
        // Added for the fixed version using overriding
        String render() {
            return "Drawing generic Shape (overridden)";
        }
    }

    static class Circle extends Shape {
        @Override
        String render() {
            return "Drawing Circle (runtime override)";
        }
    }

    static class Square extends Shape {
        @Override
        String render() {
            return "Drawing Square (runtime override)";
        }
    }

    static class Renderer {
        String draw(Shape s) {
            return "Renderer.draw(Shape)";
        }

        String draw(Circle c) {
            return "Renderer.draw(Circle)";
        }

        String draw(Square sq) {
            return "Renderer.draw(Square)";
        }

        // Fixed method: delegates to overridden method on Shape
        String drawFixed(Shape s) {
            return s.render();
        }
    }

    public static void main(String[] args) {
        Renderer renderer = new Renderer();

        // Declared as Shape, but holding Circle and Square instances
        Shape s1 = new Circle();
        Shape s2 = new Square();
        Circle directCircle = new Circle();

        System.out.println("=== Broken (Overloading -> Compile-Time Type) vs Fixed (Overriding -> Runtime Type) ===");
        System.out.printf("%-30s | %-35s%n", "BROKEN (Overloading)", "FIXED (Overriding)");
        System.out.println("---------------------------------------------------------------------");
        System.out.printf("%-30s | %-35s%n", renderer.draw(s1), renderer.drawFixed(s1));
        System.out.printf("%-30s | %-35s%n", renderer.draw(s2), renderer.drawFixed(s2));
        System.out.printf("%-30s | %-35s%n", renderer.draw(directCircle), renderer.drawFixed(directCircle));
    }
}
