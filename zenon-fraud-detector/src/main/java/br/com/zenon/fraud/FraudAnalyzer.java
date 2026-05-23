package br.com.zenon.fraud;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class FraudAnalyzer {
    List<Transaction> transactions;

    public FraudAnalyzer() {
        TransactionIngestor transactionIngestor = new TransactionIngestor();
        this.transactions = transactionIngestor.readFiles("data/PS_20174392719_1491204439457_log.csv", 50000L);
    }

    public int countFraud() {
        return transactions.size();
    }

    public List<BigDecimal> orderByAmountFraud(int limit){
        return fraudStreamSortedByAmount()
                .map(Transaction::amount)
                .limit(limit)
                .toList();
    }

    public List<String> clintesName(int limit){
        List<String> names = new ArrayList<>();
        names = fraudStreamSortedByAmount()
                .map(t -> t.transactionCustomerOrigin().name())
                .distinct()
                .limit(limit)
                .collect(Collectors.toList());

        return names;
    }

    public BigDecimal totalLoss(){
        return fraudStream().map(Transaction::amount).reduce(BigDecimal.ZERO, BigDecimal::add);
    }

    public Map<TransactionType, Long>  countFraudByType(){
//        Map<String, Long> typeQuantity = fraudStream().collect(Collectors.groupingBy(t -> t.type().name(), Collectors.counting()));
        Map<TransactionType, Long> typeQuantity = fraudStream().collect(Collectors.groupingBy(Transaction::type, Collectors.counting()));
        return typeQuantity;
    }

    private Stream<Transaction> fraudStream(){
        return transactions.stream().filter(Transaction::isFraud);
    }

    private Stream<Transaction> fraudStreamSortedByAmount() {
        return fraudStream()
                .sorted(Comparator.comparing(Transaction::amount).reversed());
//        return fraudStream()
//                .sorted((t1, t2) -> t2.amount().compareTo(t1.amount()));
    }

}
