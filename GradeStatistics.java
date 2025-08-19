import java.util.Scanner;

public class GradeStatistics {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter grade 1: ");
        while (!scanner.hasNextDouble()) {
            System.out.println("Invalid input. Please enter a numeric grade.");
            scanner.next();
            System.out.print("Enter grade 1: ");
        }
        double firstGrade = scanner.nextDouble();

        double total = firstGrade;
        double highest = firstGrade;
        double lowest = firstGrade;

        for (int i = 2; i <= 10; i++) {
            System.out.print("Enter grade " + i + ": ");
            while (!scanner.hasNextDouble()) {
                System.out.println("Invalid input. Please enter a numeric grade.");
                scanner.next();
                System.out.print("Enter grade " + i + ": ");
            }
            double grade = scanner.nextDouble();
            total += grade;

            if (grade > highest) {
                highest = grade;
            }
            if (grade < lowest) {
                lowest = grade;
            }
        }

        double average = total / 10.0;

        System.out.println("\n--- Grade Statistics ---");
        System.out.println("Average: " + average);
        System.out.println("Highest Grade: " + highest);
        System.out.println("Lowest Grade: " + lowest);

        scanner.close();
    }
}
