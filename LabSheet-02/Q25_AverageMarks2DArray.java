import java.util.Scanner;

public class Q25_AverageMarks2DArray {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter number of students: ");
        int students = sc.nextInt();
        System.out.print("Enter number of subjects: ");
        int subjects = sc.nextInt();

        if (students <= 0 || subjects <= 0) {
            System.out.println("Students and subjects must be greater than zero.");
        } else {
            int[][] marks = new int[students][subjects];

            for (int i = 0; i < students; i++) {
                for (int j = 0; j < subjects; j++) {
                    System.out.print("Enter marks for student " + (i + 1)
                            + ", subject " + (j + 1) + ": ");
                    marks[i][j] = sc.nextInt();
                }
            }

            int total = 0;
            for (int[] studentMarks : marks) {
                for (int mark : studentMarks) {
                    total += mark;
                }
            }

            double average = (double) total / (students * subjects);
            System.out.printf("Average marks = %.2f%n", average);
        }
        sc.close();
    }
}
