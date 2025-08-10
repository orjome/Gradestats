package gradestats;

import java.util.Scanner;

public class GradeStatistics {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        double total = 0;
        double maxGrade = Double.NEGATIVE_INFINITY;
        double minGrade = Double.POSITIVE_INFINITY;

        for (int i = 1; i <= 10; i++) {
            double grade;
            while (true) {
                System.out.print("Enter grade #" + i + " (0-100): ");
                if (!input.hasNextDouble()) {
                    System.out.println("Invalid input. Please enter a number.");
                    input.next(); // clear invalid token
                    continue;
                }
                grade = input.nextDouble();
                if (grade >= 0 && grade <= 100) {
                    break;
                } else {
                    System.out.println("Invalid grade. Try again (0-100).");
                }
            }

            total += grade;
            if (grade > maxGrade) maxGrade = grade;
            if (grade < minGrade) minGrade = grade;
        }

        double average = total / 10;
        System.out.println("\n--- Grade Statistics ---");
        System.out.println("Average: " + average);
        System.out.println("Maximum: " + maxGrade);
        System.out.println("Minimum: " + minGrade);

        input.close();
    }
}
