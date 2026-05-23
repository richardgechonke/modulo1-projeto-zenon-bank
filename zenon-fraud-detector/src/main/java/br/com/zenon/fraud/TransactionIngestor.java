package br.com.zenon.fraud;

import java.io.FileInputStream;
import java.math.BigDecimal;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.*;
import java.util.stream.Collectors;

public class TransactionIngestor {

    public List<Transaction> readFiles(String fileName, long limitLine){
        Path path = Path.of(fileName);
        try {
            List<String> lines = Files.readAllLines(path);
//            return lines.stream()
//            .skip(1)
//            .map(this::parseTransaction)
//            .filter(Optional::isPresent)
//            .map(Optional::get)
//            .collect(Collectors.toList());
            return lines.stream()
                    .skip(1)
                    .limit(limitLine)
                    .map(this::parseTransaction)
                    .flatMap(Optional::stream)
                    .collect(Collectors.toList());
        } catch (Exception ex){
            throw new RuntimeException("Erro ao ler o arquivo: " + fileName, ex);
        }

    }

    public List<Transaction> readFIS(String fileName) {
        try (FileInputStream fis = new FileInputStream(fileName)) {
            Scanner scanner = new Scanner(fis);

            List<Transaction> transactions = new ArrayList<>();

            int lineCount = 0;

            while (scanner.hasNextLine()) {
                String line = scanner.nextLine();
                lineCount++;
                if (lineCount == 1) {
                    continue;
                }
                if (lineCount > 1001) {
                    break;
                }
                parseTransaction(line).ifPresent(transactions::add);
            }
            return transactions;
        } catch (Exception ex){
            throw new RuntimeException("Erro ao ler o arquivo: " + fileName, ex);
        }
    }

    private Optional<Transaction> parseTransaction(String line) {
        try {
            String[] chunks = line.split(",");
            int step = Integer.parseInt(chunks[0]);
            TransactionType type = TransactionType.valueOf(chunks[1]);
            BigDecimal amount = new BigDecimal(chunks[2]);

            TransactionCustomer tcOrigin = new TransactionCustomer(
                    chunks[3],
                    new BigDecimal(chunks[4]),
                    new BigDecimal(chunks[5])
            );
            TransactionCustomer tcDestiny = new TransactionCustomer(
                    chunks[6],
                    new BigDecimal(chunks[7]),
                    new BigDecimal(chunks[8])
            );

            boolean isFraud = chunks[9].equals("1");
            boolean isFlaggedFraud = chunks[10].equals("1");

            return Optional.of(new Transaction(step, type, amount, tcOrigin, tcDestiny, isFraud, isFlaggedFraud));
        } catch (RuntimeException er){
            System.err.println("ERRO: " + line + " | " + er);
            return Optional.empty();
        }

    }

}