package br.com.zenon.fraud;

import java.math.BigDecimal;
import java.sql.Connection;
import java.util.List;

public class DBMain {
    static void main() {
        Connection connection = ConnectionFactory.getConnection();
        IO.println("Conectado com o Banco");

//        TransactionIngestor transactionIngestor = new TransactionIngestor();

//        long startTime = System.nanoTime();
//        List<Transaction> transactions = transactionIngestor.readFiles("data/PS_20174392719_1491204439457_log.csv", 10000L);
//        long endTime = System.nanoTime();
//        System.out.println("Busca: " + (endTime - startTime) / 1000000.0 + "ms");
//
//        startTime = System.nanoTime();
//        transactions.forEach(transactionSQLRepository::save);
//        endTime = System.nanoTime();
//        System.out.println("Salvar: " + (endTime - startTime) / 1000000.0 + "ms");

        TransactionSQLRepository transactionSQLRepository = new TransactionSQLRepository();

        transactionSQLRepository.findFirstByName("C1231006815").ifPresentOrElse(IO::println, () -> IO.println("Transação não encontrada para o cliente: " + "C1231006815"));
        transactionSQLRepository.findFirstByName("C12345").ifPresentOrElse(IO::println, () -> IO.println("Transação não encontrada para o cliente: " + "C12345"));

    }
}
