import java.util.Arrays;

// Q12. Printer Utility
public class Q12_PrinterUtility {

    static class Printer {
        void print(int val) {
            System.out.println("print(int): " + val);
        }

        void print(long val) {
            System.out.println("print(long): " + val);
        }

        void print(double val) {
            System.out.println("print(double): " + val);
        }

        void print(char val) {
            System.out.println("print(char): " + val);
        }

        void print(String val) {
            System.out.println("print(String): " + val);
        }

        void print(int[] val) {
            System.out.println("print(int[]): " + Arrays.toString(val));
        }

        void print(Object val) {
            System.out.println("print(Object): " + val);
        }

        void print(String... vals) {
            System.out.println("print(String...): " + Arrays.toString(vals));
        }
    }

    public static void main(String[] args) {
        Printer p = new Printer();

        // 1. Widening: short and byte widen to int; float widens to double
        short s = 12;
        byte b = 5;
        float f = 3.14f;
        p.print(s); // short -> int
        p.print(b); // byte -> int
        p.print(f); // float -> double

        // 2. Boxed types: Java resolves without unboxing first, so Integer/Character
        // match print(Object) directly instead of unboxing to int/char
        Integer boxedInt = 42;
        Character boxedChar = 'Z';
        p.print(boxedInt);
        p.print(boxedChar);

        // 3. null: calling p.print(null) directly would not compile because String,
        // int[], and String[] are unrelated reference types (ambiguous call).
        // Casting resolves the ambiguity to the exact target overload:
        p.print((String) null);
        p.print((Object) null);

        // 4. Multiple Strings vs String array: both resolve to print(String...)
        p.print("a", "b");
        p.print(new String[]{"a", "b"});
    }
}
