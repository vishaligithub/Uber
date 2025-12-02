package phonepe.clients;

import phonepe.dto.UpiPaymentRequest;
import phonepe.dto.UpiPaymentResponse;
import phonepe.model.TransactionStatus;

public class AxisBankUPIProviderClient implements UpiProviderClient{
    @Override
    public boolean verifyMobileNumber(String mobileNumber) {
        return false;
    }

    @Override
    public void fetchLinkedBankAccounts(String mobileNumber) {

    }

    @Override
    public String createVpa(String vpa) {
        return "";
    }

    @Override
    public boolean checkVpaExists(String vpa) {
        return false;
    }

    @Override
    public boolean validatePin(UpiPaymentRequest request) {
        return false;
    }

    @Override
    public double getBalance(String vpa) {
        return 0;
    }

    @Override
    public UpiPaymentResponse initiatePayment(UpiPaymentRequest request) {
        return null;
    }

    @Override
    public TransactionStatus checkTransactionStatus(String txnId) {
        return null;
    }
}
