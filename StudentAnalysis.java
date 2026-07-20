import java.util.*;
public class StudentAnalysis {

    public static void main(String[] args) {

        int students = 60;
        int subjects = 6;
        int passMarks = 40;

        String[] names = new String[students];
        int[][] marks = new int[students][subjects];
        int[] total = new int[students];

        for (int i = 0; i < students; i++) {
            names[i] = "Student" + (i + 1);

            for (int j = 0; j < subjects; j++) {
                marks[i][j] = 35 + (i + j) % 66; 
                total[i] += marks[i][j];
            }
        }

        int minIndex = 0, maxIndex = 0;

        for (int i = 1; i < students; i++) {
            if (total[i] < total[minIndex])
                minIndex = i;
            if (total[i] > total[maxIndex])
                maxIndex = i;
        }

        for (int j = 0; j < subjects; j++) {

            int sum = 0;
            int min = marks[0][j];
            int max = marks[0][j];
            int failCount = 0;

            for (int i = 0; i < students; i++) {
                sum += marks[i][j];

                if (marks[i][j] < min)
                    min = marks[i][j];
                if (marks[i][j] > max)
                    max = marks[i][j];
                if (marks[i][j] < passMarks)
                    failCount++;
            }

            System.out.println("\nSubject " + (j + 1));
            System.out.println("Average : " + (sum / (double) students));
            System.out.println("Minimum : " + min);
            System.out.println("Maximum : " + max);
            System.out.println("Failed Students : " + failCount);
        }

        int maxBacklogs = 0;
        int backlogIndex = 0;

        for (int i = 0; i < students; i++) {
            int backlogs = 0;

            for (int j = 0; j < subjects; j++) {
                if (marks[i][j] < passMarks)
                    backlogs++;
            }

            if (backlogs > maxBacklogs) {
                maxBacklogs = backlogs;
                backlogIndex = i;
            }
        }
        System.out.println("\n--------------------------------");
        System.out.println("Student with Minimum Total Marks:");
        System.out.println(names[minIndex] + " -> " + total[minIndex]);

        System.out.println("\nStudent with Maximum Total Marks (Topper):");
        System.out.println(names[maxIndex] + " -> " + total[maxIndex]);

        System.out.println("\nStudent with More Backlogs:");
        System.out.println(names[backlogIndex] + " -> Backlogs: " + maxBacklogs);
    }
}