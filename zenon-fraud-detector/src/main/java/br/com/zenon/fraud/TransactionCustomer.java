package br.com.zenon.fraud;

import java.math.BigDecimal;
import java.util.Objects;

public record TransactionCustomer(String name, BigDecimal oldBalance, BigDecimal newBalance) {
    public TransactionCustomer {
        Objects.requireNonNull(name);
        Objects.requireNonNull(oldBalance);
        Objects.requireNonNull(newBalance);
        if(name.trim().isEmpty()) throw new NullPointerException("Name não pode ser vazio");
        if(oldBalance.signum() < 0) throw new IllegalArgumentException("Old Balance menor que O(zero): " + oldBalance);
        if(newBalance.signum() < 0) throw new IllegalArgumentException("New Balance menor que O(zero): " + newBalance);
    }
}
