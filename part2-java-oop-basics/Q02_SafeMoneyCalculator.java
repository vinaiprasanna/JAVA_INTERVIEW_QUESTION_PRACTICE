// Q2. Safe Money Calculator
public class Q02_SafeMoneyCalculator {

    static class Billing {

        // Parse "199.99" into 19999 paise without using double
        static long toPaise(String rupees) {
            rupees = rupees.trim();
            boolean negative = false;
            if (rupees.startsWith("-")) {
                negative = true;
                rupees = rupees.substring(1);
            }

            int dotIndex = rupees.indexOf('.');
            long rsPart;
            long paisePart = 0;

            if (dotIndex == -1) {
                rsPart = Long.parseLong(rupees);
            } else {
                String beforeDot = rupees.substring(0, dotIndex);
                String afterDot = rupees.substring(dotIndex + 1);
                rsPart = beforeDot.isEmpty() ? 0 : Long.parseLong(beforeDot);

                if (afterDot.length() == 1) {
                    paisePart = Long.parseLong(afterDot) * 10;
                } else if (afterDot.length() >= 2) {
                    paisePart = Long.parseLong(afterDot.substring(0, 2));
                }
            }

            long total = rsPart * 100 + paisePart;
            return negative ? -total : total;
        }

        // Round discount to nearest paisa using integer arithmetic only
        static long applyDiscount(long paise, int percent) {
            long discount = (paise * percent + 50) / 100;
            return paise - discount;
        }

        // Add GST rounded to nearest paisa
        static long addGst(long paise, int rate) {
            long gst = (paise * rate + 50) / 100;
            return paise + gst;
        }

        static String format(long paise) {
            String sign = paise < 0 ? "-" : "";
            long abs = Math.abs(paise);
            long rs = abs / 100;
            long p = abs % 100;
            return sign + "Rs. " + rs + "." + (p < 10 ? "0" + p : String.valueOf(p));
        }
    }

    public static void main(String[] args) {
        // Show double issue vs exact integer paise math
        double dSum = 0.1 + 0.2;
        long exactSum = Billing.toPaise("0.1") + Billing.toPaise("0.2");
        System.out.println("Using double: 0.1 + 0.2 = " + dSum);
        System.out.println("Using paise:  0.1 + 0.2 = " + Billing.format(exactSum));

        System.out.println("\n--- Shop Bill ---");
        long item1 = Billing.toPaise("199.99");
        long item2 = Billing.toPaise("349.50");
        long item3 = Billing.toPaise("75.25");

        long subtotal = item1 + item2 + item3;
        long afterDiscount = Billing.applyDiscount(subtotal, 12);
        long finalTotal = Billing.addGst(afterDiscount, 18);

        System.out.println("Subtotal:           " + Billing.format(subtotal));
        System.out.println("After 12% discount: " + Billing.format(afterDiscount));
        System.out.println("Final (with 18% GST): " + Billing.format(finalTotal));
    }
}
