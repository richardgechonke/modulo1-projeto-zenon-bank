package br.com.zenon.fraud;

import java.math.BigDecimal;

public record Transaction(int step, TransactionType type, BigDecimal amount, TransactionCustomer transactionCustomerOrigin,
                          TransactionCustomer transactionCustomerDestin, boolean isFraud, boolean isFlaggedFraud) {

}
