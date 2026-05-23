package br.com.zenon.fraud;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.function.Function;
import java.util.stream.Collectors;

public class TransactionListRepository implements TransactionRepository {

    private List<Transaction> transactions = List.of();

    public TransactionListRepository() {
        TransactionIngestor transactionIngestor = new TransactionIngestor();
        this.transactions = transactionIngestor.readFiles("data/PS_20174392719_1491204439457_log.csv", 100000L);
    }

    @Override
    public Optional<Transaction> findFirstByName(String nameOrigin){
       return transactions.stream().filter(transaction -> transaction.transactionCustomerOrigin().name().equals(nameOrigin)).findFirst();
    }

}
