// Q6. Temperature and Grade Processor
public class Q06_TemperatureAndGradeProcessor {

    static boolean checkMark(String label, int mark) {
        System.out.println("    [evaluated " + label + " = " + mark + "]");
        return mark >= 35;
    }

    static void processStudent(String name, int m1, int m2, int m3, double w1, double w2, double w3) {
        double weightedAvg = (m1 * w1 + m2 * w2 + m3 * w3) / (w1 + w2 + w3);

        // Grade using ternary operator only
        char grade = (weightedAvg >= 90) ? 'A'
                : (weightedAvg >= 75) ? 'B'
                : (weightedAvg >= 60) ? 'C' : 'F';

        // Pass if average >= 40 AND at least two subjects >= 35
        // Short-circuit evaluation matters here:
        // If weightedAvg < 40, checkMark() calls on the right side are NEVER executed.
        boolean passed = (weightedAvg >= 40)
                && ((checkMark("sub1", m1) && checkMark("sub2", m2))
                || (checkMark("sub2", m2) && checkMark("sub3", m3))
                || (checkMark("sub1", m1) && checkMark("sub3", m3)));

        System.out.printf("Student: %-10s | Avg: %6.2f | Grade: %c | Passed: %b%n",
                name, weightedAvg, grade, passed);
    }

    public static void main(String[] args) {
        double w1 = 0.3, w2 = 0.4, w3 = 0.3;

        System.out.println("Student 1 (High scorer - || short-circuits after sub1 & sub2):");
        processStudent("Aarav", 92, 95, 88, w1, w2, w3);

        System.out.println("\nStudent 2 (Borderline pass with 2 subjects >= 35):");
        processStudent("Diya", 30, 50, 45, w1, w2, w3);

        System.out.println("\nStudent 3 (Avg >= 40, but only 1 subject >= 35 -> fails):");
        processStudent("Kabir", 95, 25, 25, w1, w2, w3);

        System.out.println("\nStudent 4 (Short-circuit edge case: Avg < 40, so && skips all subject checks):");
        processStudent("Rohan", 20, 30, 35, w1, w2, w3);
    }
}
