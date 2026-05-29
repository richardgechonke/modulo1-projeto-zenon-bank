package br.com.zenon.fraud;

import java.sql.Connection;
import java.util.List;

public class IngestionMain {
    static void main() {
        Connection connection = ConnectionFactory.getConnection();
        IO.println("Conectado com o Banco");

        EfficientTransactionIngestor transactionIngestor = new EfficientTransactionIngestor();
        TransactionSQLRepository transactionSQLRepository = new TransactionSQLRepository();

        long startTime = System.nanoTime();
        transactionIngestor.readAsBatch("data/PS_20174392719_1491204439457_log.csv", 10000L, transactionSQLRepository::saveAll );
        long endTime = System.nanoTime();
        System.out.println("Busca: " + (endTime - startTime) / 1000000.0 + "ms");

//        startTime = System.nanoTime();
//        transactionSQLRepository.saveAll(transactions);
//        endTime = System.nanoTime();
//        System.out.println("Salvar: " + (endTime - startTime) / 1000000.0 + "ms");

        transactionSQLRepository.findFirstByName("C1231006815").ifPresentOrElse(IO::println, () -> IO.println("Transação não encontrada para o cliente: " + "C1231006815"));
        transactionSQLRepository.findFirstByName("C12345").ifPresentOrElse(IO::println, () -> IO.println("Transação não encontrada para o cliente: " + "C12345"));

    }
}
