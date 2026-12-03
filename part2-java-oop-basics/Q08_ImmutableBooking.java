import java.util.Arrays;

// Q8. Immutable Booking with Deep Copy
public class Q08_ImmutableBooking {

    static final class Booking {
        private final String guestName;
        private final int roomNumber;
        private final String[] services;

        Booking(String guestName, int roomNumber, String[] services) {
            this.guestName = guestName;
            this.roomNumber = roomNumber;
            this.services = (services == null) ? new String[0] : Arrays.copyOf(services, services.length);
        }

        // Copy constructor creates an independent Booking
        Booking(Booking other) {
            this(other.guestName, other.roomNumber, other.services);
        }

        public String getGuestName() {
            return guestName;
        }

        public int getRoomNumber() {
            return roomNumber;
        }

        // Return a defensive copy, never the internal array
        public String[] getServices() {
            return Arrays.copyOf(services, services.length);
        }

        @Override
        public String toString() {
            return "Booking[guest=" + guestName + ", room=" + roomNumber
                    + ", services=" + Arrays.toString(services) + "]";
        }
    }

    public static void main(String[] args) {
        String[] initialServices = {"Breakfast", "Spa"};
        Booking booking = new Booking("Neha", 304, initialServices);
        Booking copyBooking = new Booking(booking);

        System.out.println("Original: " + booking);

        // Attempt 1: mutate the array passed into constructor
        initialServices[0] = "HACKED";
        System.out.println("After mutating input array:  " + booking);

        // Attempt 2: mutate the array returned by getter
        String[] fromGetter = booking.getServices();
        fromGetter[1] = "FREE_ROOM";
        System.out.println("After mutating getter array: " + booking);

        System.out.println("Copy booking remains intact: " + copyBooking);
    }
}
