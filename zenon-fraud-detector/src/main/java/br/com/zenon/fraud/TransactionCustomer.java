package br.com.zenon.fraud;

import java.math.BigDecimal;

public record TransactionCustomer(String name, BigDecimal oldBalance, BigDecimal newBalance) {
    public TransactionCustomer {
        if(name == null || name.trim().isEmpty()) throw new NullPointerException("Name não pode ser nulo ou vazio");
        if(oldBalance == null || oldBalance.signum() < 0) throw new IllegalArgumentException("Old Balance menor que O(zero) ou nulo: " + oldBalance);
        if(newBalance == null || newBalance.signum() < 0) throw new IllegalArgumentException("New Balance menor que O(zero) ou nulo: " + newBalance);
    }
}
