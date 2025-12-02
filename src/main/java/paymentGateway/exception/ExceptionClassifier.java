package paymentGateway.exception;

import java.net.ConnectException;
import java.net.SocketException;
import java.net.SocketTimeoutException;

public class ExceptionClassifier {

    public static ProviderErrorCategory classifyException(Exception e){

        if (e instanceof ProviderErrorException)
            return ProviderErrorCategoryFactory.getCategory(((ProviderErrorException) e).getErrorCode());

        if (e instanceof SocketException || e instanceof ConnectException || e instanceof SocketTimeoutException){
            return ProviderErrorCategory.TRANSIENT;
        }
        if (e instanceof javax.net.ssl.SSLException) {
            return ProviderErrorCategory.BUSINESS;
        }
        // Default fallback
        return ProviderErrorCategory.UNKNOWN;

    }
}
