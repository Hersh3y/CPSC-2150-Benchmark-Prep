package edu.example.printshop.template;

import edu.example.printshop.strategy.DeliveryMethod;
import edu.example.printshop.strategy.Quote;
import edu.example.printshop.strategy.QuoteCalculator;
import edu.example.printshop.util.PrintJob;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

class ReceiptExporterTest {

   /*
    @TempDir
    Path directory;

    private final PrintJob job = new PrintJob("P-1042", "Matthew Re", 40, 3);
    private final QuoteCalculator calculator = new QuoteCalculator();

    @Test
    void textReceiptPreservesExistingOutputAndCreatesParentDirectories() throws IOException {
        Path destination = directory.resolve("nested/text/receipt.txt");

        Quote quote = new TextReceiptExporter(calculator)
                .export(job, DeliveryMethod.STANDARD, destination);

        assertEquals(1700, quote.totalCents());
        assertEquals(fixture("standard-receipt.txt"), Files.readString(destination));
    }

    @Test
    void htmlReceiptPreservesExistingOutputAndCreatesParentDirectories() throws IOException {
        Path destination = directory.resolve("nested/html/receipt.html");

        Quote quote = new HtmlReceiptExporter(calculator)
                .export(job, DeliveryMethod.STANDARD, destination);

        assertEquals(1700, quote.totalCents());
        assertEquals(fixture("standard-receipt.html"), Files.readString(destination));
    }

    @Test
    void htmlEscapesCustomerProvidedText() throws IOException {
        PrintJob special = new PrintJob("<P&1>", "Zoë <A&B> \"Q\" 'R'", 1, 1);
        Path destination = directory.resolve("escaped.html");

        new HtmlReceiptExporter(calculator).export(special, DeliveryMethod.PICKUP, destination);

        String html = Files.readString(destination, StandardCharsets.UTF_8);
        assertTrue(html.contains("&lt;P&amp;1&gt;"));
        assertTrue(html.contains("Zoë &lt;A&amp;B&gt; &quot;Q&quot; &#39;R&#39;"));
        assertFalse(html.contains("<A&B>"));
    }

    @Test
    void textPreservesUnicode() throws IOException {
        Path destination = directory.resolve("unicode.txt");
        PrintJob special = new PrintJob("P-2", "Zoë 李", 1, 1);

        new TextReceiptExporter(calculator).export(special, DeliveryMethod.PICKUP, destination);

        assertTrue(Files.readString(destination, StandardCharsets.UTF_8).contains("Zoë 李"));
    }

    @Test
    void bothFormatsUseTheSelectedDeliveryMethod() throws IOException {
        Path text = directory.resolve("rush.txt");
        Path html = directory.resolve("rush.html");

        new TextReceiptExporter(calculator).export(job, DeliveryMethod.RUSH, text);
        new HtmlReceiptExporter(calculator).export(job, DeliveryMethod.RUSH, html);

        assertTrue(Files.readString(text).contains("Total: $28.00\n"));
        assertTrue(Files.readString(html).contains("<dt>Total</dt><dd>$28.00</dd>"));
    }

    @Test
    void existingReceiptFilesAreReplaced() throws IOException {
        Path text = directory.resolve("receipt.txt");
        Path html = directory.resolve("receipt.html");
        Files.writeString(text, "old receipt");
        Files.writeString(html, "old receipt");

        new TextReceiptExporter(calculator).export(job, DeliveryMethod.STANDARD, text);
        new HtmlReceiptExporter(calculator).export(job, DeliveryMethod.STANDARD, html);

        assertEquals(fixture("standard-receipt.txt"), Files.readString(text));
        assertEquals(fixture("standard-receipt.html"), Files.readString(html));
    }

    @Test
    void writeFailuresReachTheCaller() throws IOException {
        Path fileInsteadOfDirectory = directory.resolve("blocked");
        Files.writeString(fileInsteadOfDirectory, "This is a file.");

        assertThrows(IOException.class,
                () -> new TextReceiptExporter(calculator).export(job, DeliveryMethod.STANDARD,
                        fileInsteadOfDirectory.resolve("receipt.txt")));
        assertThrows(IOException.class,
                () -> new HtmlReceiptExporter(calculator).export(job, DeliveryMethod.STANDARD,
                        fileInsteadOfDirectory.resolve("receipt.html")));
    }

    private String fixture(String name) throws IOException {
        try (var input = getClass().getResourceAsStream("/receipts/" + name)) {
            if (input == null) {
                throw new IOException("Missing fixture: " + name);
            }
            return new String(input.readAllBytes(), StandardCharsets.UTF_8);
        }
    }

    @Test
    void textExportRunsThroughTheBaseExporter() throws IOException {
        IReceiptExporter exporter = new TextReceiptExporter(calculator);
        Path destination = directory.resolve("base/text/receipt.txt");

        Quote quote = exporter.export(job, DeliveryMethod.STANDARD, destination);

        assertEquals(1700, quote.totalCents());
        assertEquals(fixture("standard-receipt.txt"), Files.readString(destination));
    }

    @Test
    void htmlExportRunsThroughTheBaseExporter() throws IOException {
        IReceiptExporter exporter = new HtmlReceiptExporter(calculator);
        Path destination = directory.resolve("base/html/receipt.html");

        Quote quote = exporter.export(job, DeliveryMethod.STANDARD, destination);

        assertEquals(1700, quote.totalCents());
        assertEquals(fixture("standard-receipt.html"), Files.readString(destination));
    }

    */
}
