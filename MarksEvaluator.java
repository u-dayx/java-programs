public class MarksEvaluator {

    public static int calculateTotal(int m1, int m2, int m3) {
        return m1 + m2 + m3;
    }

    public static double calculateAverage(int total, int subjects) {
        return (double) total / subjects;
    }

    public static String getGrade(double average) {
        if (average >= 90) {
            return "A+";
        } else if (average >= 80) {
            return "A";
        } else if (average >= 70) {
            return "B";
        } else if (average >= 60) {
            return "C";
        } else if (average >= 35) {
            return "D";
        } else {
            return "Fail";
        }
    }

    public static void printReport(String name, int total, double average, String grade) {
        System.out.println("Student: " + name);
        System.out.println("Total Marks: " + total);
        System.out.printf("Average: %.2f%n", average);
        System.out.println("Grade: " + grade);
    }

    public static void main(String[] args) {
        String studentName = "Aarav";
        int total = calculateTotal(84, 78, 91);
        double average = calculateAverage(total, 3);
        String grade = getGrade(average);

        printReport(studentName, total, average, grade);
    }
}