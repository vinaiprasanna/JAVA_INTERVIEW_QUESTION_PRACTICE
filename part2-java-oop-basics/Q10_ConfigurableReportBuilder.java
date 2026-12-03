// Q10. Configurable Report Builder
public class Q10_ConfigurableReportBuilder {

    // Approach (a): Telescoping constructors with chaining
    static class TelescopingReport {
        private final String title;
        private final String author;
        private final int pages;
        private final String format;
        private final String colour;

        TelescopingReport(String title) {
            this(title, "Anonymous");
        }

        TelescopingReport(String title, String author) {
            this(title, author, 10);
        }

        TelescopingReport(String title, String author, int pages) {
            this(title, author, pages, "PDF");
        }

        TelescopingReport(String title, String author, int pages, String format) {
            this(title, author, pages, format, "Color");
        }

        TelescopingReport(String title, String author, int pages, String format, String colour) {
            this.title = title;
            this.author = author;
            this.pages = pages;
            this.format = format;
            this.colour = colour;
        }

        @Override
        public String toString() {
            return "Report[title=" + title + ", author=" + author + ", pages=" + pages
                    + ", format=" + format + ", colour=" + colour + "]";
        }
    }

    // Approaches (b) Static Factory Methods & (c) Nested Builder inside Report
    static class Report {
        private final String title;
        private final String author;
        private final int pages;
        private final String format;
        private final String colour;

        private Report(String title, String author, int pages, String format, String colour) {
            this.title = title;
            this.author = author;
            this.pages = pages;
            this.format = format;
            this.colour = colour;
        }

        // Approach (b): Static factory methods
        public static Report quick(String title) {
            return new Report(title, "Anonymous", 10, "PDF", "Color");
        }

        public static Report full(String title, String author, int pages) {
            return new Report(title, author, pages, "PDF", "Color");
        }

        // Approach (c): Nested Builder class
        public static class Builder {
            private final String title; // required
            private String author = "Anonymous";
            private int pages = 10;
            private String format = "PDF";
            private String colour = "Color";

            public Builder(String title) {
                this.title = title;
            }

            public Builder author(String author) {
                this.author = author;
                return this;
            }

            public Builder pages(int pages) {
                this.pages = pages;
                return this;
            }

            public Builder format(String format) {
                this.format = format;
                return this;
            }

            public Builder colour(String colour) {
                this.colour = colour;
                return this;
            }

            public Report build() {
                return new Report(title, author, pages, format, colour);
            }
        }

        @Override
        public String toString() {
            return "Report[title=" + title + ", author=" + author + ", pages=" + pages
                    + ", format=" + format + ", colour=" + colour + "]";
        }
    }

    public static void main(String[] args) {
        TelescopingReport r1 = new TelescopingReport("Annual Sales", "Priya", 42, "PDF", "Color");
        Report r2 = Report.full("Annual Sales", "Priya", 42);
        Report r3 = new Report.Builder("Annual Sales")
                .author("Priya")
                .pages(42)
                .format("PDF")
                .colour("Color")
                .build();

        Report quick = Report.quick("Quick Summary");

        System.out.println("Telescoping:    " + r1);
        System.out.println("Static Factory: " + r2);
        System.out.println("Builder:        " + r3);
        System.out.println("Quick Factory:  " + quick);

        /*
         * Choice for many optional fields:
         * I would choose the Builder pattern because telescoping constructors become
         * hard to read and maintain when there are many optional fields of the same
         * type (like multiple Strings). Builder lets callers set only what they need
         * by name, keeps the Report object immutable, and stays readable.
         */
    }
}
