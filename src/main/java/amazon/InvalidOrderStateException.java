package amazon;

public class InvalidOrderStateException extends RuntimeException{

    private String orderId;

    public InvalidOrderStateException(String message, String orderId) {
        super(message);
        this.orderId = orderId;
    }
}
