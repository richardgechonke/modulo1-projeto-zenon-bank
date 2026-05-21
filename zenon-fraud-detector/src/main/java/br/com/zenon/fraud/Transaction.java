package br.com.zenon.fraud;

import java.math.BigDecimal;
import java.util.Objects;

public record Transaction(int step, TransactionType type, BigDecimal amount, TransactionCustomer transactionCustomerOrigin,
                          TransactionCustomer transactionCustomerDestin, boolean isFraud, boolean isFlaggedFraud) {
    public Transaction {
        Objects.requireNonNull(amount);
        Objects.requireNonNull(type);
        if(step < 1) throw new IllegalArgumentException("Step não pode ser menor que 1(um): " + step);
        if(amount.signum() < 0) throw new IllegalArgumentException("Amount é menor que O(zero): " + amount);
     }
}
