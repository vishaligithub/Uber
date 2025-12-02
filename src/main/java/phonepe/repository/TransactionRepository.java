package phonepe.repository;

import phonepe.model.Transaction;

import java.util.List;

public interface TransactionRepository {

    void save(Transaction response);
    List<Transaction> find(String txnId);
}
