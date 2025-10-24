import java.util.Scanner;

public class StudentMarks {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        System.out.print("Enter marks for subject 1: ");
        int m1 = sc.nextInt();
        
        System.out.print("Enter marks for subject 2: ");
        int m2 = sc.nextInt();
        
        System.out.print("Enter marks for subject 3: ");
        int m3 = sc.nextInt();
        
        int total = totalMarks(m1, m2, m3);
        double average = averageMarks(m1, m2, m3);
        char grade = grade(average);
        
        System.out.println("Total Marks: " + total);
        System.out.println("Average Marks: " + average);
        System.out.println("Grade: " + grade);
        
        sc.close();
    }

    public static int totalMarks(int m1, int m2, int m3) {
        return m1 + m2 + m3;
    }

    public static double averageMarks(int m1, int m2, int m3) {
        return (m1 + m2 + m3) / 3.0;
    }

    public static char grade(double avg) {
        if (avg >= 90) {
            return 'A';
        } else if (avg >= 80) {
            return 'B';
        } else if (avg >= 70) {
            return 'C';
        } else {
            return 'F';
        }
    }
}
