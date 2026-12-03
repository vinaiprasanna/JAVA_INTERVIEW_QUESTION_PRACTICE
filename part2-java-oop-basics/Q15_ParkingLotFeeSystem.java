// Q15. Parking Lot Fee System
public class Q15_ParkingLotFeeSystem {

    static class Vehicle {
        final String plate;
        final String type; // "BIKE", "CAR", "TRUCK"
        final String ownerName;

        Vehicle(String plate) {
            this(plate, "CAR");
        }

        Vehicle(String plate, String type) {
            this(plate, type, "Walk-in Owner");
        }

        Vehicle(String plate, String type, String ownerName) {
            this.plate = plate;
            this.type = type.toUpperCase();
            this.ownerName = ownerName;
        }

        Vehicle(Vehicle other) {
            this(other.plate, other.type, other.ownerName);
        }
    }

    static class ParkingTicket {
        static final int VALET = 1;       // Rs. 50.00
        static final int COVERED = 2;     // Rs. 30.00
        static final int EV_CHARGING = 4; // Rs. 80.00

        private final Vehicle vehicle;
        private final int extrasFlags;

        ParkingTicket(Vehicle vehicle, int extrasFlags) {
            this.vehicle = new Vehicle(vehicle);
            this.extrasFlags = extrasFlags;
        }

        // Hourly rate in paise using ternary operator
        private long getHourlyRatePaise() {
            return vehicle.type.equals("BIKE") ? 2000L
                    : vehicle.type.equals("CAR") ? 4000L
                    : 7000L; // TRUCK / others
        }

        private long getExtrasPaise() {
            long extras = 0;
            if ((extrasFlags & VALET) != 0) extras += 5000L;
            if ((extrasFlags & COVERED) != 0) extras += 3000L;
            if ((extrasFlags & EV_CHARGING) != 0) extras += 8000L;
            return extras;
        }

        // 1. By hours (int)
        long calculateFee(int hours) {
            if (hours < 0) hours = 0;
            return hours * getHourlyRatePaise() + getExtrasPaise();
        }

        // 2. By minutes (long), billed per started hour or rounded to nearest paisa
        long calculateFee(long minutes) {
            if (minutes < 0) minutes = 0;
            long ratePerHour = getHourlyRatePaise();
            // Proportional fee rounded to nearest paisa using integer arithmetic
            long timeFeePaise = (minutes * ratePerHour + 30L) / 60L;
            return timeFeePaise + getExtrasPaise();
        }

        // 3. By entry and exit epoch timestamps in milliseconds (long, long)
        long calculateFee(long entryTimeMillis, long exitTimeMillis) {
            long diffMillis = Math.max(0L, exitTimeMillis - entryTimeMillis);
            long minutes = (diffMillis + 59999L) / 60000L; // round up partial minutes
            return calculateFee(minutes);
        }

        // 4. By hours with discount code (String)
        long calculateFee(int hours, String discountCode) {
            long total = calculateFee(hours);
            int discountPercent = 0;
            if ("FIRST20".equalsIgnoreCase(discountCode)) {
                discountPercent = 20;
            } else if ("STUDENT10".equalsIgnoreCase(discountCode)) {
                discountPercent = 10;
            }
            long discount = (total * discountPercent + 50L) / 100L;
            return total - discount;
        }

        static String formatPaise(long paise) {
            long rs = paise / 100;
            long p = paise % 100;
            return "Rs. " + rs + "." + (p < 10 ? "0" + p : String.valueOf(p));
        }

        void printReceipt(String label, long feePaise) {
            System.out.println(vehicle.plate + " (" + vehicle.type + ", " + vehicle.ownerName + ") ["
                    + label + "] -> " + formatPaise(feePaise));
        }
    }

    public static void main(String[] args) {
        Vehicle v1 = new Vehicle("KA01AB1234");
        Vehicle v2 = new Vehicle("MH12XY9988", "BIKE");
        Vehicle v3 = new Vehicle("DL04TR5500", "TRUCK", "Ramesh Logistics");
        Vehicle v4 = new Vehicle("TN09EV4321", "CAR", "Kavya");
        Vehicle v5 = new Vehicle("KA05MN7777", "BIKE", "Arun");

        ParkingTicket t1 = new ParkingTicket(v1, ParkingTicket.COVERED);
        ParkingTicket t2 = new ParkingTicket(v2, 0);
        ParkingTicket t3 = new ParkingTicket(v3, ParkingTicket.VALET | ParkingTicket.COVERED);
        ParkingTicket t4 = new ParkingTicket(v4, ParkingTicket.EV_CHARGING);
        ParkingTicket t5 = new ParkingTicket(v5, ParkingTicket.VALET);

        t1.printReceipt("3 hours", t1.calculateFee(3));
        t2.printReceipt("45 minutes", t2.calculateFee(45L));
        t3.printReceipt("entry/exit 2h 15m", t3.calculateFee(1_000_000L, 1_000_000L + 135L * 60_000L));
        t4.printReceipt("4 hours + FIRST20", t4.calculateFee(4, "FIRST20"));
        t5.printReceipt("2 hours + STUDENT10", t5.calculateFee(2, "STUDENT10"));
    }
}
