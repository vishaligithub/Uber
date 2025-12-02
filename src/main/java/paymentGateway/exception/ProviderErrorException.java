package paymentGateway.exception;

import lombok.Data;

@Data
public class ProviderErrorException extends RuntimeException{
    private final String errorCode;

    public ProviderErrorException(String errorCode, String message){
        super(message);
        this.errorCode = errorCode;
    }



}
