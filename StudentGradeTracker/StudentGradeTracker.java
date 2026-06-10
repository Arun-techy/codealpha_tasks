import java.util.ArrayList;
import java.util.Scanner;

public class StudentGradeTracker {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        ArrayList<String> studentNames = new ArrayList<>();
        ArrayList<Integer> studentGrades = new ArrayList<>();

        System.out.print("Enter number of students: ");
        int n = sc.nextInt();
        sc.nextLine();

        for (int i = 0; i < n; i++) {

            System.out.println("\nStudent " + (i + 1));

            System.out.print("Enter Student Name: ");
            String name = sc.nextLine();

            System.out.print("Enter Grade: ");
            int grade = sc.nextInt();
            sc.nextLine();

            studentNames.add(name);
            studentGrades.add(grade);
        }

        int total = 0;
        int highest = studentGrades.get(0);
        int lowest = studentGrades.get(0);

        for (int grade : studentGrades) {
            total += grade;

            if (grade > highest) {
                highest = grade;
            }

            if (grade < lowest) {
                lowest = grade;
            }
        }

        double average = (double) total / n;

        System.out.println("\n========== STUDENT GRADE REPORT ==========");

        for (int i = 0; i < n; i++) {
            System.out.println(
                    "Student: " + studentNames.get(i)
                            + " | Grade: " + studentGrades.get(i));
        }

        System.out.println("\n------------- SUMMARY -------------");
        System.out.println("Average Score : " + average);
        System.out.println("Highest Score : " + highest);
        System.out.println("Lowest Score  : " + lowest);

        sc.close();
    }
}