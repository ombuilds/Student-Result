package studentresult.exception;

public class InvalidMarksException extends Exception {

    public InvalidMarksException(int marks) {
        super("Marks must be between 0 and 100. Entered: " + marks);
    }
}
