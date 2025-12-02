package paymentGateway.exception;

public class PaymentServiceException extends RuntimeException{

    private final String errorCode;

    public PaymentServiceException(String message){
        super(message);
        this.errorCode = "UNKNOWN";
    }

    public PaymentServiceException(String message, String errorCOde){
        super(message);
        this.errorCode = errorCOde;
    }
}
