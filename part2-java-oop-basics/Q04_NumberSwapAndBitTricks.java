// Q4. Number Swap and Bit Tricks
public class Q04_NumberSwapAndBitTricks {

    static void swapDemo(int a, int b) {
        System.out.print("Before swap: a=" + a + ", b=" + b);
        a = a ^ b;
        b = a ^ b;
        a = a ^ b;
        System.out.println(" -> After swap: a=" + a + ", b=" + b);
    }

    static boolean isPowerOfTwo(int n) {
        return n > 0 && (n & (n - 1)) == 0;
    }

    static int countSetBits(int n) {
        int count = 0;
        while (n != 0) {
            count += (n & 1);
            n = n >>> 1; // unsigned shift handles negative ints without infinite loop
        }
        return count;
    }

    static boolean isOdd(int n) {
        return (n & 1) != 0;
    }

    static int multiplyBy8(int n) {
        return n << 3;
    }

    static int divideBy4(int n) {
        return n >> 2;
    }

    public static void main(String[] args) {
        System.out.println("--- XOR Swap ---");
        swapDemo(5, 9);
        swapDemo(-12, 34);

        int[] tests = {1, 7, 16, 24, -16};
        System.out.println("\n--- Bit Tricks on 5 Test Values ---");
        for (int n : tests) {
            System.out.println("n = " + n
                    + " | powerOf2=" + isPowerOfTwo(n)
                    + " | setBits=" + countSetBits(n)
                    + " | isOdd=" + isOdd(n)
                    + " | *8=" + multiplyBy8(n)
                    + " | /4=" + divideBy4(n));
        }

        int neg = -16;
        System.out.println("\n--- Signed (>>) vs Unsigned (>>>) Right Shift on " + neg + " ---");
        System.out.println("-16 >> 2  = " + (neg >> 2) + " (preserves sign bit)");
        System.out.println("-16 >>> 2 = " + (neg >>> 2) + " (fills left with 0s, becomes large positive)");
    }
}
