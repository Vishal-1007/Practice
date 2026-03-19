package order_service.exception;

public class DuplicateOrderException extends RuntimeException {

    public DuplicateOrderException() {
        super();
    }

    public DuplicateOrderException(String message) {
        super(message);
    }

    public DuplicateOrderException(String message, Throwable cause) {
        super(message, cause);
    }
}
