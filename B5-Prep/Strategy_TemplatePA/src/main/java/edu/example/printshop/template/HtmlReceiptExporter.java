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

public final class HtmlReceiptExporter {
    private final QuoteCalculator calculator;

    public HtmlReceiptExporter(QuoteCalculator calculator) {
        this.calculator = calculator;
    }

    public Quote export(PrintJob job, DeliveryMethod deliveryMethod, Path destination)
            throws IOException {
        if (!destination.toString().endsWith(".html")) {
            throw new IllegalArgumentException("HTML receipts require a .html destination.");
        }

        Quote quote = calculator.calculate(job, deliveryMethod);

        String content = "<!doctype html>\n"
                + "<html lang=\"en\">\n"
                + "<head><meta charset=\"UTF-8\"><title>Print receipt</title></head>\n"
                + "<body>\n"
                + "<h1>Campus Print Shop</h1>\n"
                + "<dl>\n"
                + "<dt>Job</dt><dd>" + escape(job.jobId()) + "</dd>\n"
                + "<dt>Customer</dt><dd>" + escape(job.customerName()) + "</dd>\n"
                + "<dt>Pages</dt><dd>" + job.totalPages() + "</dd>\n"
                + "<dt>Delivery</dt><dd>" + deliveryMethod + "</dd>\n"
                + "<dt>Printing</dt><dd>" + Money.format(quote.printingCents()) + "</dd>\n"
                + "<dt>Delivery fee</dt><dd>" + Money.format(quote.deliveryCents()) + "</dd>\n"
                + "<dt>Total</dt><dd>" + Money.format(quote.totalCents()) + "</dd>\n"
                + "</dl>\n"
                + "<p>Thank you for printing with us.</p>\n"
                + "</body>\n</html>\n";

        Path parent = destination.toAbsolutePath().getParent();
        Files.createDirectories(parent);
        Files.writeString(destination, content, StandardCharsets.UTF_8);
        return quote;
    }

    private String escape(String value) {
        return value.replace("&", "&amp;")
                .replace("<", "&lt;")
                .replace(">", "&gt;")
                .replace("\"", "&quot;")
                .replace("'", "&#39;");
    }
}
