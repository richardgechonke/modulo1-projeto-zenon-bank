package br.com.zenon.fraud;

import java.math.BigDecimal;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Optional;

public class TransactionSQLRepository implements TransactionRepository{

    @Override
    public void save(Transaction transaction) {
        String sql = """
                insert into transactions (
                	step, type, amount, name_origin, old_balance_origin, new_balance_origin, name_recipient, old_balance_recipient, new_balance_recipient, is_fraud, is_flagged_fraud
                )
                values (
                	?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?
                );
                """;
        try (Connection conn = ConnectionFactory.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql)){

            ps.setInt(1, transaction.step());
            ps.setString(2, transaction.type().name());
            ps.setBigDecimal(3, transaction.amount());

            ps.setString(4, transaction.transactionCustomerOrigin().name());
            ps.setBigDecimal(5, transaction.transactionCustomerOrigin().oldBalance());
            ps.setBigDecimal(6, transaction.transactionCustomerOrigin().newBalance());

            ps.setString(7, transaction.transactionCustomerDestin().name());
            ps.setBigDecimal(8, transaction.transactionCustomerDestin().oldBalance());
            ps.setBigDecimal(9, transaction.transactionCustomerDestin().newBalance());

            ps.setBoolean(10, transaction.isFraud());
            ps.setBoolean(11, transaction.isFlaggedFraud());

            ps.execute();
//            IO.println("Salvo com sucesso!!");
        } catch (SQLException e) {
            throw new RuntimeException("Erro ao salvar nova transação! " + e);
        }

    }

    @Override
    public Optional<Transaction> findFirstByName(String nameOrigin) {

        String sql = """
                SELECT id, step, `type`, amount, name_origin, old_balance_origin, new_balance_origin,
                name_recipient, old_balance_recipient, new_balance_recipient, is_fraud, is_flagged_fraud
                FROM zenon_frauds.transactions
                WHERE name_origin = ?
                """;

        try (Connection conn = ConnectionFactory.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)){
            ps.setString(1, nameOrigin);
            try(ResultSet rs = ps.executeQuery()){
                if(rs.next()) {
                    Transaction transaction = mapResultSetToTransaction(rs);
                    return Optional.of(transaction);
                } else {
                    IO.println("Transação não encontrada para a origin: " + nameOrigin);
                    return Optional.empty();
                }

            }
        } catch (SQLException e) {
            throw new RuntimeException("Transação não encontrada para a origin: " + nameOrigin + " | " +e);
        }

    }

    private Transaction mapResultSetToTransaction(ResultSet rs) {
        try {
            int step = rs.getInt("step");
            TransactionType type = TransactionType.valueOf(rs.getString("type"));
            BigDecimal amount = rs.getBigDecimal("amount");

            String nameOrigin = rs.getString("name_origin");
            BigDecimal oldBalanceOrigin = rs.getBigDecimal("old_balance_origin");
            BigDecimal newBalanceOrigin = rs.getBigDecimal("new_balance_origin");
            TransactionCustomer transactionCustomerOrigin = new TransactionCustomer(nameOrigin, oldBalanceOrigin, newBalanceOrigin);

            String nameRecipient = rs.getString("name_recipient");
            BigDecimal oldBalanceRecipient = rs.getBigDecimal("old_balance_recipient");
            BigDecimal newBalanceRecipient = rs.getBigDecimal("new_balance_recipient");
            TransactionCustomer transactionCustomerDestin = new TransactionCustomer(nameRecipient, oldBalanceRecipient, newBalanceRecipient);

            boolean isFraud = rs.getBoolean("is_fraud");
            boolean isFlaggedFraud = rs.getBoolean("is_flagged_fraud");

            return new Transaction(step, type, amount, transactionCustomerOrigin, transactionCustomerDestin, isFraud, isFlaggedFraud);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }


}
