// Q3. Overflow Detector
public class Q03_OverflowDetector {

    static class SafeMath {

        static int add(int a, int b) {
            long result = (long) a + (long) b;
            if (result > Integer.MAX_VALUE || result < Integer.MIN_VALUE) {
                throw new ArithmeticException("Integer overflow in add(" + a + ", " + b + ")");
            }
            return (int) result;
        }

        static int multiply(int a, int b) {
            long result = (long) a * (long) b;
            if (result > Integer.MAX_VALUE || result < Integer.MIN_VALUE) {
                throw new ArithmeticException("Integer overflow in multiply(" + a + ", " + b + ")");
            }
            return (int) result;
        }

        static byte toByte(int value) {
            if (value < Byte.MIN_VALUE || value > Byte.MAX_VALUE) {
                throw new ArithmeticException("Truncation overflow in toByte(" + value + "): out of byte range [-128, 127]");
            }
            return (byte) value;
        }
    }

    public static void main(String[] args) {
        // Valid calls first
        System.out.println("SafeMath.add(150, 250) = " + SafeMath.add(150, 250));
        System.out.println("SafeMath.multiply(300, 400) = " + SafeMath.multiply(300, 400));
        System.out.println("SafeMath.toByte(100) = " + SafeMath.toByte(100));

        // Overflow cases
        try {
            System.out.println(SafeMath.add(Integer.MAX_VALUE, 1));
        } catch (ArithmeticException e) {
            System.out.println("Caught: " + e.getMessage());
        }

        try {
            System.out.println(SafeMath.multiply(100000, 100000));
        } catch (ArithmeticException e) {
            System.out.println("Caught: " + e.getMessage());
        }

        try {
            System.out.println(SafeMath.toByte(200));
        } catch (ArithmeticException e) {
            System.out.println("Caught: " + e.getMessage());
        }
    }
}
