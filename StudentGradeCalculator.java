import java.util.Scanner;
public class StudentGradeCalculator {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // Declare variables
        int quizMarks;
        int assignmentMarks;
        int midTermMarks;
        int finalMarks;
        while (true) {
            System.out.print("Enter Your Quiz Marks (out of 15): ");
            if (sc.hasNextInt()) {
                quizMarks = sc.nextInt();

                if (quizMarks >= 0 && quizMarks <= 15) {
                    break; // Valid input, exit the loop
                } else {
                    System.out.println("Invalid input?Please enter a number between 0 and 15.");
                }
            } else {
                System.out.println("Invalid input? Please enter a valid number.");
                sc.next(); // Clear the buffer
            }
        }
        while (true) {
            System.out.print("Enter Your Assignment Marks (out of 10): ");
            if (sc.hasNextInt()) {
                assignmentMarks = sc.nextInt();
                if (assignmentMarks >= 0 && assignmentMarks <= 10) {
                    break;
                } else {
                    System.out.println("Invalid input? Please enter a marks between 0 and 10.");
                }
            } else {
                System.out.println("Invalid input? Please enter a valid marks.");
                sc.next();
            }
        }
        while (true) {
            System.out.print("Enter Your Mid-Term Marks (out of 25): ");
            if (sc.hasNextInt()) {
                midTermMarks = sc.nextInt();
                if (midTermMarks >= 0 && midTermMarks <= 25) {
                    break; // Valid input, exit the loop
                } else {
                    System.out.println("Invalid input? Please enter marks between 0 and 25.");
                }
            } else {
                System.out.println("Invalid input? Please enter a valid marks.");
                sc.next();
            }
        }
        while (true) {
            System.out.print("Enter Your Final Marks (out of 50): ");
            if (sc.hasNextInt()) {
                finalMarks = sc.nextInt();
                if (finalMarks >= 0 && finalMarks <= 50) {
                    break;
                } else {
                    System.out.println("Invalid input ? Please enter a your marks between 0 and 50.");
                }
            } else {
                System.out.println("Invalid input ? Please enter a valid marks.");
                sc.next();
            }
        }
        // Calculate total marks
        int totalMarks = quizMarks + assignmentMarks + midTermMarks + finalMarks;

        double average = (double) totalMarks / 100 * 100;

        // Display total marks
        System.out.println("Total Marks = " + totalMarks);
        System.out.println("Average = " + average);

        // finding grade using if-else statements
        String grade;

        if (average >= 85) {
            grade = "A";
        } else if (average >= 70 && average < 85) {
            grade = "B";
        } else if (average >= 50 && average < 70) {
            grade = "C";
        } else {
            grade = "Fail";
        }

        // Display the final grade
        System.out.println("Grade = " + grade);
    }
}