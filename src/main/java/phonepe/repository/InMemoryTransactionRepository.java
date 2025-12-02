package phonepe.repository;

import phonepe.model.Transaction;

import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

public class InMemoryTransactionRepository implements TransactionRepository{

    private final Map<String, List<Transaction>> transactionMap = new ConcurrentHashMap<>(Map.of());

    @Override
    public void save(Transaction response) {
        List<Transaction> transactions = transactionMap.get(response.getSenderVpaId());
        transactions.add(response);
        transactionMap.put(response.getSenderVpaId(), transactions);
    }

    @Override
    public List<Transaction> find(String txnId) {
        return transactionMap.get(txnId);
    }

}
