package arraytest;
import java.util.Scanner;

public class StudentPerformance {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[][] marks = new int[3][4];

        for (int i = 0; i < marks.length; i++) {
            System.out.println("Enter marks for Class " + (i + 1) + ":");
            for (int j = 0; j < marks[i].length; j++) {
                System.out.print("Student " + (j + 1) + ": ");
                marks[i][j] = sc.nextInt();
            }
        }

        int overallTopperMark = marks[0][0];
        int topperClass = 1;
        int topperStudent = 1;

        System.out.println("\n--- Class-wise Performance ---");
        for (int i = 0; i < marks.length; i++) {
            int classTotal = 0;
            int classHighest = marks[i][0];

            System.out.print("Class " + (i + 1) + " marks: ");
            for (int j = 0; j < marks[i].length; j++) {
                System.out.print(marks[i][j] + " ");
                classTotal += marks[i][j];

                if (marks[i][j] > classHighest) {
                    classHighest = marks[i][j];
                }

                if (marks[i][j] > overallTopperMark) {
                    overallTopperMark = marks[i][j];
                    topperClass = i + 1;
                    topperStudent = j + 1;
                }
            }

            System.out.println();
            System.out.println("Class " + (i + 1) + " Total: " + classTotal);
            System.out.println("Class " + (i + 1) + " Highest: " + classHighest);
            System.out.println();
        }

        System.out.println("--- Overall Topper ---");
        System.out.println("Topper Mark: " + overallTopperMark + " (Class " + topperClass + ", Student " + topperStudent + ")");

        sc.close();
    }
}