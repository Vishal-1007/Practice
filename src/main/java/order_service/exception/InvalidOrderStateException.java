package order_service.exception;

public class InvalidOrderStateException extends RuntimeException {

    public InvalidOrderStateException() {
        super();
    }

    public InvalidOrderStateException(String message) {
        super(message);
    }

    public InvalidOrderStateException(String message, Throwable cause) {
        super(message, cause);
    }
}
