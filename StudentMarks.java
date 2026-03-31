import java.util.Scanner;
import java.util.Arrays;

public class StudentMarks {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        System.out.print("Enter number of students: ");
        int n = sc.nextInt();

        int[] marks = new int[n];
        int sum = 0;
        int highest = 0;
        int rangeCount = 0;
        for (int i = 0; i < n; i++) {
            System.out.print("Enter mark of student " + (i + 1) + ": ");
            marks[i] = sc.nextInt();
            sum += marks[i];
            if (marks[i] > highest) {
                highest = marks[i];
            }
            if (marks[i] >= 15 && marks[i] <= 20) {
                rangeCount++;
            }
        }

                double average = (double) sum / n;
        Arrays.sort(marks);
        System.out.println("\nAll Marks:");
        for (int i = 0; i < n; i++) {
            System.out.print(marks[i] + " ");
        }

        System.out.println("\n\nAverage Mark: " + average);
        System.out.println("Highest Mark: " + highest);

        System.out.println("Top 3 Marks:");
        for (int i = n - 1; i >= n - 3 && i >= 0; i--) {
            System.out.println(marks[i]);
        }

        System.out.println("Students with marks between 15 and 20: " + rangeCount);
    }
}

