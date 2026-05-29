package br.com.zenon.fraud;

import java.util.List;
import java.util.Optional;

public interface TransactionRepository {
    void save(Transaction transaction);
    void saveAll(List<Transaction> transactions);
    Optional<Transaction> findFirstByName(String nameOrigin);
}
