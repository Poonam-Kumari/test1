import java.util.Scanner;

public class StudentGradesAnalyzer {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Ask the user how many students
        System.out.print("Enter number of students: ");
        int n = sc.nextInt();

        int[] marks = new int[n];

        // Input marks
        for (int i = 0; i < n; i++) {
            System.out.print("Enter mark for student " + (i + 1) + ": ");
            marks[i] = sc.nextInt();
        }

        // Calculate sum, max, min
        int sum = 0;
        int max = marks[0];
        int min = marks[0];

        for (int m : marks) {
            sum += m;
            if (m > max) max = m;
            if (m < min) min = m;
        }

        double average = (double) sum / n;

        // Print results
        System.out.println("Average Score: " + average);
        System.out.println("Highest Score: " + max);
        System.out.println("Lowest Score: " + min);
    }
}
