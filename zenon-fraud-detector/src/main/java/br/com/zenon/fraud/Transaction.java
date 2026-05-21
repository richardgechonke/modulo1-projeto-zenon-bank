package br.com.zenon.fraud;

import java.math.BigDecimal;

public record Transaction(int step, TransactionType type, BigDecimal amount, TransactionCustomer transactionCustomerOrigin,
                          TransactionCustomer transactionCustomerDestin, boolean isFraud, boolean isFlaggedFraud) {
    public Transaction {
        if(step < 1) throw new IllegalArgumentException("Step não pode ser menor que 1(um): " + step);
        if(amount == null || amount.signum() < 0) throw new IllegalArgumentException("Amount é menor que O(zero): " + amount);
        if(type == null) throw new NullPointerException("Type não pode ser nulo");
    }
}
