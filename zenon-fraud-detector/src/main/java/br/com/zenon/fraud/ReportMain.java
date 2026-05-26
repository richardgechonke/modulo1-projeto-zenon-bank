package br.com.zenon.fraud;

import java.text.DecimalFormat;
import java.text.NumberFormat;
import java.util.Currency;
import java.util.Locale;
import java.util.ResourceBundle;

public class ReportMain {
    static void main(String[] args) {

        String language = (args.length > 0 ? args[0] : "pt");

        Locale locale = Locale.of(language);

        NumberFormat integerFormatter = NumberFormat.getIntegerInstance(locale);
        NumberFormat currencyFormatter = DecimalFormat.getCurrencyInstance(locale);
        currencyFormatter.setCurrency(Currency.getInstance("USD"));

        ResourceBundle resourceBundle = ResourceBundle.getBundle("report", locale);

        TransactionReport transactionReport = new TransactionReport();
        TransactionReport.Statistics statistics = transactionReport.generateReport("data/PS_20174392719_1491204439457_log.csv");

        String formatterTotalTransaction = integerFormatter.format(statistics.totalTransactions());
        String formatterTotalFrauds = integerFormatter.format(statistics.totalFrauds());
        String formatterTotalAmount = currencyFormatter.format(statistics.totalAmount());
        String msgTotalTransctions = resourceBundle.getString("label.total.transctions");
        String msgTotalFraudes = resourceBundle.getString("label.total.frauds");
        String msgTotalAmount = resourceBundle.getString("label.total.amount");

        IO.println("""
                %s: %s
                %s: %s
                %s: %s
                """.formatted(
                        msgTotalTransctions, formatterTotalTransaction,
                        msgTotalFraudes, formatterTotalFrauds,
                        msgTotalAmount, formatterTotalAmount
                )
        );
    }
}
