import java.util.Scanner;

public class Lab_task2 {
    public static void main(String[] args) {
        
        Scanner input = new Scanner(System.in); 
        
        System.out.print("Enter marks for Quiz (out of 15):");
        int quiz = input.nextInt();

        System.out.print("Enter marks for Assignment (out of 10):");
        int assignment = input.nextInt();

        System.out.print("Enter marks for Mid-term (out of 25):");
        int mid = input.nextInt();

        System.out.print("Enter marks for Final (out of 50):");
        int terminal = input.nextInt();

       
        int total_marks = quiz + assignment + mid + terminal;
        double average = (double) total_marks; 

        System.out.println("Total Marks = " + total_marks);
        System.out.println("Average = " + average);

       
        String grade;
        if (average >= 85 && average <= 100) {
            grade = "A";
        } else if (average >= 80 && average <= 84) {
            grade = "A-";
        } else if (average >= 75 && average <= 79) {
            grade = "B+";
        } else if (average >= 71 && average <= 74) {
            grade = "B";
        } else if (average >= 68 && average <= 70) {
            grade = "B-";
        } else if (average >= 64 && average <= 67) {
            grade = "C+";
        } else if (average >= 61 && average <= 63) {
            grade = "C";
        } else if (average >= 58 && average <= 60) {
            grade = "C-";
        } else if (average >= 54 && average <= 57) {
            grade = "D+";
        } else if (average >= 50 && average <= 53) {
            grade = "D";
        } else {
            grade = "F";
        }
        System.out.println("Grade = " + grade);
        input.close();
    }
}
