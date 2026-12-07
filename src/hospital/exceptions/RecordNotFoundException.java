package hospital.exceptions;

// Custom Exception for handling record not found scenarios
public class RecordNotFoundException extends RuntimeException{
    public RecordNotFoundException(String message) {
        super(message);
    }
}
