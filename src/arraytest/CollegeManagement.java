package arraytest;
import java.util.Scanner;

public class CollegeManagement {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[][][] marks = new int[2][2][3];

        for (int i = 0; i < marks.length; i++) {
            System.out.println("Enter marks for Department " + (i + 1) + ":");
            for (int j = 0; j < marks[i].length; j++) {
                System.out.println("  Class " + (j + 1) + ":");
                for (int k = 0; k < marks[i][j].length; k++) {
                    System.out.print("    Student " + (k + 1) + ": ");
                    marks[i][j][k] = sc.nextInt();
                }
            }
        }

        int overallHighest = marks[0][0][0];

        System.out.println("\n--- College Report ---");
        for (int i = 0; i < marks.length; i++) {
            int deptHighest = marks[i][0][0];
            System.out.println("Department " + (i + 1) + ":");

            for (int j = 0; j < marks[i].length; j++) {
                int classSum = 0;
                System.out.print("  Class " + (j + 1) + " marks: ");

                for (int k = 0; k < marks[i][j].length; k++) {
                    System.out.print(marks[i][j][k] + " ");
                    classSum += marks[i][j][k];

                    if (marks[i][j][k] > deptHighest) {
                        deptHighest = marks[i][j][k];
                    }

                    if (marks[i][j][k] > overallHighest) {
                        overallHighest = marks[i][j][k];
                    }
                }

                double classAvg = (double) classSum / marks[i][j].length;
                System.out.println("| Average: " + classAvg);
            }

            System.out.println("  Department " + (i + 1) + " Highest Mark: " + deptHighest);
            System.out.println();
        }

        System.out.println("Overall Highest Mark: " + overallHighest);

        sc.close();
    }
}