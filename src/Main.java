import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Step 1: Input number of subjects
        System.out.print("Enter the number of subjects: ");
        int numSubjects = scanner.nextInt();

        int totalMarks = 0;

        // Step 2: Take marks for each subject (out of 100)
        for (int i = 1; i <= numSubjects; i++) {
            int marks;
            while (true) {
                System.out.print("Enter marks for Subject " + i + " (0-100): ");
                marks = scanner.nextInt();

                // Validation
                if (marks >= 0 && marks <= 100) {
                    break;
                } else {
                    System.out.println("Invalid input! Please enter a value between 0 and 100.");
                }
            }
            totalMarks += marks;
        }

        // Step 3: Calculate Average Percentage
        double averagePercentage = (double) totalMarks / numSubjects;

        // Step 4: Grade Calculation
        String grade;
        if (averagePercentage >= 90) {
            grade = "A+";
        } else if (averagePercentage >= 80) {
            grade = "A";
        } else if (averagePercentage >= 70) {
            grade = "B";
        } else if (averagePercentage >= 60) {
            grade = "C";
        } else if (averagePercentage >= 50) {
            grade = "D";
        } else {
            grade = "F";
        }

        // Step 5: Display Results
        System.out.println("\n===== Student Grade Report =====");
        System.out.println("Total Marks: " + totalMarks + " / " + (numSubjects * 100));
        System.out.printf("Average Percentage: %.2f%%\n", averagePercentage);
        System.out.println("Grade: " + grade);

        scanner.close();
    }
}
