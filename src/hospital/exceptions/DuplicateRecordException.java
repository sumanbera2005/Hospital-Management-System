package hospital.exceptions;

// Custom exception for duplicate records
public class DuplicateRecordException extends RuntimeException{
    public DuplicateRecordException(String message) {
        super(message);
    }
}
