package studentresult.dao;

import studentresult.model.Result;

import java.sql.*;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class ResultDAO {

    // Save marks for one student in one subject
    public void addResult(int studentId, int subjectId, int marks) throws SQLException {
        String sql = "INSERT INTO results (student_id, subject_id, marks) VALUES (?, ?, ?)";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, studentId);
            stmt.setInt(2, subjectId);
            stmt.setInt(3, marks);
            stmt.executeUpdate();
        }
    }

    // Fetch all subject-wise results for a student
    // Uses JOIN to get student name and subject name alongside marks
    public List<Result> getResultsByStudent(int studentId) throws SQLException {
        List<Result> results = new ArrayList<>();
        String sql = "SELECT s.student_id, s.name, sub.subject_name, r.marks " +
                     "FROM results r " +
                     "JOIN students s   ON r.student_id  = s.student_id " +
                     "JOIN subjects sub ON r.subject_id  = sub.subject_id " +
                     "WHERE r.student_id = ? " +
                     "ORDER BY sub.subject_name";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, studentId);
            ResultSet rs = stmt.executeQuery();

            while (rs.next()) {
                results.add(new Result(
                    rs.getInt("student_id"),
                    rs.getString("name"),
                    rs.getString("subject_name"),
                    rs.getInt("marks")
                ));
            }
        }
        return results;
    }

    // Average marks per subject across all students — uses AVG + GROUP BY
    // Returns a Map: subject name → average marks
    public Map<String, Double> getAverageMarksBySubject() throws SQLException {
        Map<String, Double> averages = new HashMap<>();
        String sql = "SELECT sub.subject_name, AVG(r.marks) AS avg_marks " +
                     "FROM results r " +
                     "JOIN subjects sub ON r.subject_id = sub.subject_id " +
                     "GROUP BY sub.subject_name " +
                     "ORDER BY avg_marks DESC";

        try (Connection conn = DBConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                averages.put(rs.getString("subject_name"), rs.getDouble("avg_marks"));
            }
        }
        return averages;
    }

    // Top scorer per subject — uses MAX + GROUP BY + JOIN
    public void printTopScorerPerSubject() throws SQLException {
        String sql = "SELECT sub.subject_name, s.name, MAX(r.marks) AS highest " +
                     "FROM results r " +
                     "JOIN students s   ON r.student_id  = s.student_id " +
                     "JOIN subjects sub ON r.subject_id  = sub.subject_id " +
                     "GROUP BY sub.subject_name, s.name " +
                     "ORDER BY sub.subject_name";

        try (Connection conn = DBConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            System.out.println("\n--- Top Scorer Per Subject ---");
            System.out.printf("%-20s | %-20s | %s%n", "Subject", "Student", "Marks");
            System.out.println("-".repeat(55));

            while (rs.next()) {
                System.out.printf("%-20s | %-20s | %d%n",
                    rs.getString("subject_name"),
                    rs.getString("name"),
                    rs.getInt("highest"));
            }
        }
    }

    // Students who failed in at least one subject — uses HAVING
    public void printFailedStudents() throws SQLException {
        String sql = "SELECT s.name, COUNT(*) AS failed_subjects " +
                     "FROM results r " +
                     "JOIN students s ON r.student_id = s.student_id " +
                     "WHERE r.marks < 40 " +
                     "GROUP BY s.name " +
                     "HAVING COUNT(*) >= 1 " +
                     "ORDER BY failed_subjects DESC";

        try (Connection conn = DBConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            System.out.println("\n--- Students with Failed Subject(s) ---");
            boolean found = false;
            while (rs.next()) {
                found = true;
                System.out.printf("%-20s — Failed in %d subject(s)%n",
                    rs.getString("name"),
                    rs.getInt("failed_subjects"));
            }
            if (!found) System.out.println("No students have failed any subject.");
        }
    }
}
