package edu.example.printshop.template;

import edu.example.printshop.strategy.DeliveryMethod;
import edu.example.printshop.strategy.Quote;
import edu.example.printshop.strategy.QuoteCalculator;
import edu.example.printshop.util.Money;
import edu.example.printshop.util.PrintJob;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Objects;

public final class TextReceiptExporter {
    private final QuoteCalculator calculator;

    public TextReceiptExporter(QuoteCalculator calculator) {
        this.calculator = Objects.requireNonNull(calculator, "calculator");
    }

    public Quote export(PrintJob job, DeliveryMethod deliveryMethod, Path destination)
            throws IOException {
        if (!destination.toString().endsWith(".txt")) {
            throw new IllegalArgumentException("Text receipts require a .txt destination.");
        }

        Quote quote = calculator.calculate(job, deliveryMethod);

        String content = "CAMPUS PRINT SHOP\n"
                + "Job: " + job.jobId() + "\n"
                + "Customer: " + job.customerName() + "\n"
                + "Pages: " + job.totalPages() + "\n"
                + "Delivery: " + deliveryMethod + "\n"
                + "Printing: " + Money.format(quote.printingCents()) + "\n"
                + "Delivery fee: " + Money.format(quote.deliveryCents()) + "\n"
                + "Total: " + Money.format(quote.totalCents()) + "\n"
                + "Thank you for printing with us.\n";

        Path parent = destination.toAbsolutePath().getParent();
        Files.createDirectories(parent);
        Files.writeString(destination, content, StandardCharsets.UTF_8);
        return quote;
    }
}
