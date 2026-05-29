package br.com.zenon.fraud;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.function.Function;
import java.util.stream.Collectors;

public class TransactionMapRepository implements TransactionRepository {

     private Map<String,Transaction> transactionMap = new HashMap<>();

    public TransactionMapRepository() {
        TransactionIngestor transactionIngestor = new TransactionIngestor();
        List<Transaction> transactions = transactionIngestor.readFiles("data/PS_20174392719_1491204439457_log.csv", 100000L);
        this.transactionMap = transactions.stream().collect(Collectors.toMap(transaction -> transaction.transactionCustomerOrigin().name(), Function.identity()));
    }

    @Override
    public void save(Transaction transaction) {
        this.transactionMap.putIfAbsent(transaction.transactionCustomerOrigin().name(), transaction);
    }

    @Override
    public void saveAll(List<Transaction> transactions) {
        this.transactionMap = transactions.stream().collect(Collectors.toMap(transaction -> transaction.transactionCustomerOrigin().name(), Function.identity()));
    }

    @Override
    public Optional<Transaction> findFirstByName(String nameOrigin){
        return Optional.ofNullable(transactionMap.get(nameOrigin));
    }

}
