package br.com.zenon.fraud;

import java.math.BigDecimal;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Objects;
import java.util.Optional;
import java.util.stream.Stream;

public class TransactionReport {

    private record ReportTransaction(BigDecimal amount, boolean isFraud){
        private ReportTransaction {
            Objects.requireNonNull(amount);
            if (amount.signum() < 0) throw new IllegalArgumentException("Amount é menor que O(zero): " + amount);
        }
    }

    public record Statistics(long totalTransactions, long totalFrauds, BigDecimal totalAmount){
        private final static Statistics ZERO = new Statistics(0,0,BigDecimal.ZERO);

        private Statistics addReportTransaction(ReportTransaction rt){
            return new Statistics(this.totalTransactions + 1,
                    this.totalFrauds + (rt.isFraud ? 1 : 0),
                    this.totalAmount.add(rt.amount));
        }

        private Statistics add(Statistics other){
            return new Statistics(totalTransactions + other.totalTransactions,
                    totalFrauds + other.totalFrauds,
                    totalAmount.add(other.totalAmount));
        }
    }

    public Statistics generateReport(String fileName) {
        Path path = Path.of(fileName);
        try(Stream<String> lines = Files.lines(path)) {
            return lines
                    .skip(1)
                    .map(this::parseReportTransaction)
                    .flatMap(Optional::stream)
                    .reduce(
                        Statistics.ZERO,
                        Statistics::addReportTransaction,
                        Statistics::add
                    );
        } catch (Exception ex){
            throw new RuntimeException("Erro ao ler o arquivo: " + fileName, ex);
        }
    }

    private Optional<ReportTransaction> parseReportTransaction(String line) {
        try {
            String[] chunks = line.split(",");
            BigDecimal amount = new BigDecimal(chunks[2]);
            boolean isFraud = chunks[9].equals("1");
            return Optional.of(new ReportTransaction(amount, isFraud));
        } catch (RuntimeException er){
            System.err.println("ERRO: " + line + " | " + er);
            return Optional.empty();
        }
    }
}
