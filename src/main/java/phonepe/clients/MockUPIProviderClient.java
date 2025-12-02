package phonepe.clients;

import phonepe.dto.UpiPaymentRequest;
import phonepe.dto.UpiPaymentResponse;
import phonepe.model.BankAccount;
import phonepe.model.TransactionStatus;
import phonepe.model.Vpa;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;

public class MockUPIProviderClient implements UpiProviderClient{

    private Map<String, Long> accountBalanceToVpaMap = new HashMap<>();
    private Map<String, UpiPaymentResponse> txnsMap = new HashMap<>();
    private Map<String, List<BankAccount>> mobileToBank = new HashMap<>();
    private Map<String, Vpa> vpaMap = new HashMap<>();

    @Override
    public boolean verifyMobileNumber(String mobileNumber) {
        return false;
    }

    @Override
    public void fetchLinkedBankAccounts(String mobileNumber) {
        mobileToBank.get(mobileNumber);
    }

    @Override
    public String createVpa(String vpa) {
        return "";
    }

    @Override
    public boolean checkVpaExists(String vpa) {
        return accountBalanceToVpaMap.containsKey(vpa);
    }

    @Override
    public boolean validatePin(UpiPaymentRequest request) {
        if (!vpaMap.containsKey(request.getSenderVpa())){
            return false;
        }
        Vpa vpa = vpaMap.get(request.getSenderVpa());
        return vpa.getUpiPin() == request.getUpiPin();
    }

    @Override
    public double getBalance(String vpa) {
        return accountBalanceToVpaMap.get(vpa);
    }

    @Override
    public UpiPaymentResponse initiatePayment(UpiPaymentRequest request) {
        long balance = accountBalanceToVpaMap.get(request.getSenderVpa());
        if (balance < request.getAmount()){
            return new UpiPaymentResponse(TransactionStatus.FAILED,"Insufficient Funds");
        }

        accountBalanceToVpaMap.put(request.getSenderVpa(), balance-request.getAmount());
        return new UpiPaymentResponse(request, UUID.randomUUID().toString(),
                "reference"+request.getTransactionType()+System.currentTimeMillis());
    }

    @Override
    public TransactionStatus checkTransactionStatus(String txnId) {
        if (!txnsMap.containsKey(txnId)){
            return null;
        }
        return txnsMap.get(txnId).getTxnStatus();
    }
}
