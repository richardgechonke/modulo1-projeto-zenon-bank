package br.com.zenon.fraud;

public class Main {
    static void main() {
//        TransactionCustomer tco1 = new TransactionCustomer("C1231006815", new BigDecimal("170136.0"), new BigDecimal("160296.36"));
//        TransactionCustomer tcd1 = new TransactionCustomer("M1979787155", new BigDecimal("0.0"), new BigDecimal("0.0"));
//        Transaction t1 = new Transaction(1,
//                PAYMENT,
//                new BigDecimal("9839.64"),
//                tco1,
//                tcd1,
//                false,
//                false);
//
//        TransactionCustomer tco2 = new TransactionCustomer("C1280323807", new BigDecimal("850002.52"), new BigDecimal("0.0"));
//        TransactionCustomer tcd2 = new TransactionCustomer("C873221189", new BigDecimal("6510099.11"), new BigDecimal("7360101.63"));
//
//        Transaction t2 =
//                new Transaction(743,
//                        CASH_OUT,
//                        new BigDecimal(850002.52),
//                        tco2,
//                        tcd2,true,
//                        false);
//
//        IO.println(t1);
//        IO.println(t2);
        System.out.println("-------------------------------");
        TransactionIngestor transactionIngestor = new TransactionIngestor();
//        List<Transaction> transactions = transactionIngestor.readFiles("data/PS_20174392719_1491204439457_log.csv", 1000L);
//        List<Transaction> transactionList = transactionIngestor.readFIS("data/PS_20174392719_1491204439457_log.csv");
//        System.out.println("-------------------------------");
//        transactions.stream().limit(10).forEach(IO::println);
//        System.out.println("-------------------------------");
//        transactionList.stream().limit(10).forEach(IO::println);

//        List<Transaction> transactionNewList = transactionIngestor.readFiles("data/paysim_with_bad_data.csv", 1000L);
//        System.out.println("-------------------------------");
//        transactionNewList.stream().limit(10).forEach(IO::println);

        FraudAnalyzer fraudAnalyzer = new FraudAnalyzer();

        long countFraud = fraudAnalyzer.countFraud();
        IO.println("\n1. Total de Fraudes: " + countFraud);

        IO.println("\n2. Top 3 Fraudes de Maior Valor: ");
//        fraudAnalyzer.orderByAmountFraud(3).forEach(amount -> System.out.println("- %.2f".formatted(amount)) );
        fraudAnalyzer.orderByAmountFraud(3).forEach(amount -> IO.println("- %.2f".formatted(amount)));

        IO.println("\n3. Clientes Suspeitos: ");
        fraudAnalyzer.clintesName(5).forEach(System.out::println);

        IO.println("\n4. Prejuízo Total: " + fraudAnalyzer.totalLoss());

        IO.println("\n5. Fraudes por Tipo:: ");
        fraudAnalyzer.countFraudByType().forEach((type, quantity)-> {
            System.out.println("- " + type.name() + ": " + quantity);
        });

        TransactionRepository transactionRepository;

        transactionRepository = new TransactionListRepository();
        String client1 = "C1231006815";
        String client2 = "C12345";
        String clientLast = "C1868032458";

        transactionRepository.findFirstByName(client1).ifPresentOrElse(IO::println, () -> IO.println("Transação não encontrada para o cliente: " + client1));
        transactionRepository.findFirstByName(client2).ifPresentOrElse(IO::println, () -> IO.println("Transação não encontrada para o cliente: " + client2));

        long startTime = System.nanoTime();
        transactionRepository.findFirstByName(clientLast).ifPresentOrElse(IO::println, () -> IO.println("Transação não encontrada para o cliente: " + clientLast));
        long endTime = System.nanoTime();
        System.out.println("Time 1: " + (endTime - startTime) / 1000000.0 + "ms");

        transactionRepository = new TransactionMapRepository();

        startTime = System.nanoTime();
        transactionRepository.findFirstByName(clientLast).ifPresentOrElse(IO::println, () -> IO.println("Transação não encontrada para o cliente: " + clientLast));;
        endTime = System.nanoTime();
        System.out.println("Time 2: " + (endTime - startTime) / 1000000.0 + "ms");

        startTime = System.nanoTime();
        IO.println(transactionRepository.findFirstByName(clientLast));
        endTime = System.nanoTime();
        System.out.println("Time 3: " + (endTime - startTime) / 1000000.0 + "ms");

    }
}
