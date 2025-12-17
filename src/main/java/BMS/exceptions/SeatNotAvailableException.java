package BMS.exceptions;

public class SeatNotAvailableException extends RuntimeException{

//    private final String errorCode;

    public SeatNotAvailableException(String message){
        super(message);
//        this.errorCode = errorCode;
    }
}


