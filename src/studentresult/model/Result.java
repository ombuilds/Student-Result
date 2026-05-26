package studentresult.model;

public class Result {

    private int    studentId;
    private String studentName;
    private String subjectName;
    private int    marks;
    private String grade;

    public Result(int studentId, String studentName, String subjectName, int marks) {
        this.studentId   = studentId;
        this.studentName = studentName;
        this.subjectName = subjectName;
        this.marks       = marks;
        this.grade       = calculateGrade(marks);
    }

    // Grade is derived automatically from marks — no manual input needed
    private String calculateGrade(int marks) {
        if (marks >= 90) return "A+";
        if (marks >= 80) return "A";
        if (marks >= 70) return "B";
        if (marks >= 60) return "C";
        if (marks >= 40) return "D";
        return "F";
    }

    public int     getStudentId()   { return studentId; }
    public String  getStudentName() { return studentName; }
    public String  getSubjectName() { return subjectName; }
    public int     getMarks()       { return marks; }
    public String  getGrade()       { return grade; }
    public boolean isPassed()       { return marks >= 40; }

    @Override
    public String toString() {
        return String.format("%-20s | %-18s | Marks: %3d | Grade: %s | %s",
                studentName, subjectName, marks, grade,
                isPassed() ? "PASS" : "FAIL");
    }
}
