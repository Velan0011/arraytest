package arraytest;
import java.util.Scanner;

public class StudentMarks {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[] marks = new int[10];

        System.out.println("Enter marks for 10 students:");
        for (int i = 0; i < marks.length; i++) {
            System.out.print("Student " + (i + 1) + ": ");
            marks[i] = sc.nextInt();
        }

        System.out.println("\n--- All Student Marks ---");
        for (int i = 0; i < marks.length; i++) {
            System.out.print(marks[i] + " ");
        }
        System.out.println();

        int highest = marks[0];
        int lowest = marks[0];
        int sum = 0;
        int passCount = 0;
        int failCount = 0;

        for (int i = 0; i < marks.length; i++) {
            if (marks[i] > highest) {
                highest = marks[i];
            }
            if (marks[i] < lowest) {
                lowest = marks[i];
            }

            sum += marks[i];

            if (marks[i] >= 35) {
                passCount++;
            } else {
                failCount++;
            }
        }

        double average = (double) sum / marks.length;

        System.out.println("\n--- Results ---");
        System.out.println("Highest Mark: " + highest);
        System.out.println("Lowest Mark: " + lowest);
        System.out.println("Average Mark: " + average);
        System.out.println("Passed Students: " + passCount);
        System.out.println("Failed Students: " + failCount);

        sc.close();
    }
}