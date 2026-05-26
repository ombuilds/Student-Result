package studentresult;

import studentresult.exception.InvalidMarksException;
import studentresult.exception.StudentNotFoundException;
import studentresult.service.ResultService;

import java.sql.SQLException;
import java.util.Scanner;

public class Main {

    private static final ResultService service = new ResultService();
    private static final Scanner       scanner = new Scanner(System.in);

    public static void main(String[] args) {
        System.out.println("=============================================");
        System.out.println("   Student Result Management System");
        System.out.println("=============================================");

        boolean running = true;
        while (running) {
            printMenu();
            int choice = readInt("Enter choice: ");

            try {
                switch (choice) {
                    case 1  -> registerStudent();
                    case 2  -> enterMarks();
                    case 3  -> viewResultCard();
                    case 4  -> service.listAllStudents();
                    case 5  -> service.listAllSubjects();
                    case 6  -> service.printSubjectAverages();
                    case 7  -> service.printTopScorers();
                    case 8  -> service.printFailedStudents();
                    case 9  -> { System.out.println("Goodbye!"); running = false; }
                    default -> System.out.println("Invalid option. Choose 1-9.");
                }
            } catch (StudentNotFoundException e) {
                System.out.println("Error: " + e.getMessage());
            } catch (InvalidMarksException e) {
                System.out.println("Error: " + e.getMessage());
            } catch (SQLException e) {
                System.out.println("Database error: " + e.getMessage());
            }

            System.out.println();
        }

        scanner.close();
    }

    private static void printMenu() {
        System.out.println("\n--- Menu ---");
        System.out.println("1.  Register Student");
        System.out.println("2.  Enter Marks");
        System.out.println("3.  View Result Card");
        System.out.println("4.  List All Students");
        System.out.println("5.  List All Subjects");
        System.out.println("6.  Subject-wise Average Marks");
        System.out.println("7.  Top Scorer Per Subject");
        System.out.println("8.  Students with Failed Subjects");
        System.out.println("9.  Exit");
    }

    private static void registerStudent() throws SQLException {
        System.out.print("Enter student name       : ");
        String name = scanner.nextLine().trim();
        System.out.print("Enter department         : ");
        String dept = scanner.nextLine().trim();
        service.addStudent(name, dept);
    }

    private static void enterMarks()
            throws SQLException, StudentNotFoundException, InvalidMarksException {

        service.listAllStudents();
        int studentId = readInt("Enter Student ID : ");

        service.listAllSubjects();
        int subjectId = readInt("Enter Subject ID  : ");

        int marks = readInt("Enter Marks (0-100): ");
        service.enterMarks(studentId, subjectId, marks);
    }

    private static void viewResultCard()
            throws SQLException, StudentNotFoundException {
        int studentId = readInt("Enter Student ID: ");
        service.printResultCard(studentId);
    }

    private static int readInt(String prompt) {
        System.out.print(prompt);
        while (!scanner.hasNextInt()) {
            System.out.print("Please enter a valid number: ");
            scanner.next();
        }
        int val = scanner.nextInt();
        scanner.nextLine();
        return val;
    }
}
