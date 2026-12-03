// Q5. Type Promotion Lab
public class Q05_TypePromotionLab {

    static String getType(byte x) { return "byte"; }
    static String getType(short x) { return "short"; }
    static String getType(char x) { return "char"; }
    static String getType(int x) { return "int"; }
    static String getType(long x) { return "long"; }
    static String getType(float x) { return "float"; }
    static String getType(double x) { return "double"; }

    static String getBoxedType(Object o) {
        return o.getClass().getSimpleName();
    }

    public static void main(String[] args) {
        // 1. byte + byte yields int
        byte b1 = 10, b2 = 20;
        var byteSum = b1 + b2;
        System.out.println("1) byte + byte = " + byteSum
                + " | primitive type: " + getType(b1 + b2)
                + " | boxed: " + getBoxedType(b1 + b2));

        // 2. char + int yields int
        char ch = 'A';
        int num = 5;
        var charIntSum = ch + num;
        System.out.println("2) char + int  = " + charIntSum
                + " | primitive type: " + getType(ch + num)
                + " | boxed: " + getBoxedType(ch + num));

        // 3. Compound assignment silently truncates
        int x = 5;
        x *= 2.5; // equivalent to x = (int)(x * 2.5) -> 12
        int y = 7;
        y *= 0.9; // 7 * 0.9 = 6.3 -> truncated to 6
        System.out.println("3) Compound x=5; x *= 2.5 -> " + x + " (type: " + getType(x) + "), y=7; y *= 0.9 -> " + y);

        // 4. Integer division vs floating-point division
        var intDiv = 7 / 2;
        var floatDiv = 7 / 2.0;
        System.out.println("4) 7 / 2   = " + intDiv + " (" + getType(7 / 2) + ")");
        System.out.println("   7 / 2.0 = " + floatDiv + " (" + getType(7 / 2.0) + ")");

        // 5. int to float conversion loses precision for large values (24-bit mantissa)
        int bigInt = 16777217; // 2^24 + 1
        float f = bigInt;
        System.out.println("5) Original int = " + bigInt + " (" + getType(bigInt) + ")");
        System.out.println("   As float     = " + (int) f + " (stored in " + getType(f) + ", lost 1!)");
    }
}
