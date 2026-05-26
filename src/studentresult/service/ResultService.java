package studentresult.service;

import studentresult.dao.ResultDAO;
import studentresult.dao.StudentDAO;
import studentresult.exception.InvalidMarksException;
import studentresult.exception.StudentNotFoundException;
import studentresult.model.Result;
import studentresult.model.Student;
import studentresult.model.Subject;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

public class ResultService {

    private final StudentDAO studentDAO = new StudentDAO();
    private final ResultDAO  resultDAO  = new ResultDAO();

    // Register a new student
    public int addStudent(String name, String department) throws SQLException {
        Student student = new Student(name, department);
        int id = studentDAO.addStudent(student);
        System.out.println("Student registered. Assigned ID: " + id);
        return id;
    }

    // Enter marks for a student in a subject
    public void enterMarks(int studentId, int subjectId, int marks)
            throws SQLException, StudentNotFoundException, InvalidMarksException {

        // Validate student exists
        Student student = studentDAO.getStudentById(studentId);
        if (student == null) throw new StudentNotFoundException(studentId);

        // Validate marks range
        if (marks < 0 || marks > 100) throw new InvalidMarksException(marks);

        resultDAO.addResult(studentId, subjectId, marks);
        System.out.println("Marks saved successfully for student: " + student.getName());
    }

    // Print full result card for a student
    // Uses an ArrayList to hold results and compute total + average in Java
    public void printResultCard(int studentId)
            throws SQLException, StudentNotFoundException {

        Student student = studentDAO.getStudentById(studentId);
        if (student == null) throw new StudentNotFoundException(studentId);

        List<Result> results = resultDAO.getResultsByStudent(studentId);

        if (results.isEmpty()) {
            System.out.println("No results found for student ID: " + studentId);
            return;
        }

        System.out.println("\n========================================");
        System.out.println("  Result Card — " + student.getName());
        System.out.println("  Department : " + student.getDepartment());
        System.out.println("========================================");
        System.out.printf("%-20s | %-18s | %s | %s | %s%n",
                "Name", "Subject", "Marks", "Grade", "Status");
        System.out.println("-".repeat(72));

        // Compute total and collect failed subjects using ArrayList
        int total = 0;
        List<String> failedSubjects = new ArrayList<>();

        for (Result r : results) {
            System.out.println(r);
            total += r.getMarks();
            if (!r.isPassed()) failedSubjects.add(r.getSubjectName());
        }

        double average = (double) total / results.size();

        System.out.println("-".repeat(72));
        System.out.printf("Total Marks : %d / %d%n", total, results.size() * 100);
        System.out.printf("Percentage  : %.2f%%%n", average);
        System.out.printf("Overall     : %s%n",
                failedSubjects.isEmpty() ? "PASS" : "FAIL — Failed in: " + failedSubjects);
        System.out.println("========================================");
    }

    // List all students
    public void listAllStudents() throws SQLException {
        List<Student> students = studentDAO.getAllStudents();
        if (students.isEmpty()) {
            System.out.println("No students registered.");
            return;
        }
        System.out.println("\n--- All Students ---");
        for (Student s : students) System.out.println(s);
    }

    // List all available subjects with IDs (used when entering marks)
    public void listAllSubjects() throws SQLException {
        List<Subject> subjects = studentDAO.getAllSubjects();
        System.out.println("\n--- Available Subjects ---");
        for (Subject s : subjects) System.out.println(s);
    }

    // Average marks per subject — uses HashMap from ResultDAO
    public void printSubjectAverages() throws SQLException {
        Map<String, Double> averages = resultDAO.getAverageMarksBySubject();
        if (averages.isEmpty()) {
            System.out.println("No result data available.");
            return;
        }
        System.out.println("\n--- Average Marks Per Subject ---");
        for (Map.Entry<String, Double> entry : averages.entrySet()) {
            System.out.printf("%-20s : %.2f%n", entry.getKey(), entry.getValue());
        }
    }

    // Top scorer per subject
    public void printTopScorers() throws SQLException {
        resultDAO.printTopScorerPerSubject();
    }

    // Students who failed
    public void printFailedStudents() throws SQLException {
        resultDAO.printFailedStudents();
    }
}
