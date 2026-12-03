// Q16. Library Fine Calculator
public class Q16_LibraryFineCalculator {

    static class Book {
        final String isbn;
        final String title;
        final String author;

        Book(String title) {
            this("UNKNOWN-ISBN", title, "Unknown Author");
        }

        Book(String isbn, String title) {
            this(isbn, title, "Unknown Author");
        }

        Book(String isbn, String title, String author) {
            this.isbn = isbn;
            this.title = title;
            this.author = author;
        }

        @Override
        public String toString() {
            return "\"" + title + "\" by " + author;
        }
    }

    static class Member {
        final String name;
        final boolean isPremium;

        Member(String name, boolean isPremium) {
            this.name = name;
            this.isPremium = isPremium;
        }

        void borrow(Book book) {
            borrow(book, 14);
        }

        void borrow(Book book, int days) {
            System.out.println(name + " borrowed " + book + " for " + days + " days.");
        }

        void borrow(Book... books) {
            System.out.println(name + " borrowed " + books.length + " book(s) via varargs:");
            for (Book b : books) {
                System.out.println("  - " + b);
            }
        }

        // Fine computed in integer paise: Rs. 5.00/day = 500 paise/day
        int calculateFine(int days) {
            if (days <= 0) return 0;
            return days * 500;
        }

        long calculateFine(long milliseconds) {
            if (milliseconds <= 0) return 0;
            long msPerDay = 24L * 60L * 60L * 1000L;
            long days = (milliseconds + msPerDay - 1) / msPerDay; // ceiling division
            return days * 500L;
        }

        int calculateFine(int days, boolean isPremiumMember) {
            int baseFine = calculateFine(days);
            // Premium members get 50% fine waiver using integer arithmetic
            return isPremiumMember ? (baseFine / 2) : baseFine;
        }

        static String formatFine(long paise) {
            long rs = paise / 100;
            long p = paise % 100;
            return "Rs. " + rs + "." + (p < 10 ? "0" + p : String.valueOf(p));
        }
    }

    public static void main(String[] args) {
        Book b1 = new Book("Clean Code");
        Book b2 = new Book("978-0134685991", "Effective Java");
        Book b3 = new Book("978-0262033848", "CLRS", "Cormen et al.");

        Member m1 = new Member("Riya", false);
        Member m2 = new Member("Aditya", true);

        // Overloaded borrow calls
        m1.borrow(b1);
        m1.borrow(b2, 7);

        // Varargs borrow calls (multiple args and 0 args)
        m2.borrow(b1, b2, b3);
        m2.borrow();

        // Widening overload test:
        // short widens to int (nearest wider primitive), so calculateFine(int) is chosen over calculateFine(long)
        short lateShort = 4;
        System.out.println("\nFine for short(4) [picks int overload]: "
                + Member.formatFine(m1.calculateFine(lateShort)));

        // long literal picks calculateFine(long milliseconds)
        long twoAndHalfDaysMs = (long) (2.5 * 24 * 60 * 60 * 1000);
        System.out.println("Fine for 2.5 days in ms [picks long overload]: "
                + Member.formatFine(m1.calculateFine(twoAndHalfDaysMs)));

        // Premium discount overload
        System.out.println("Fine for 4 days (non-premium): "
                + Member.formatFine(m1.calculateFine(4, m1.isPremium)));
        System.out.println("Fine for 4 days (premium):     "
                + Member.formatFine(m2.calculateFine(4, m2.isPremium)));
    }
}
