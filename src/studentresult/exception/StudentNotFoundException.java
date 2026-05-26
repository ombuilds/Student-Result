package studentresult.exception;

public class StudentNotFoundException extends Exception {

    public StudentNotFoundException(int studentId) {
        super("No student found with ID: " + studentId);
    }
}
