# Campus Print Shop

A small, working Java 25 application for a live refactoring lesson. It prices a
print job and exports a receipt as both plain text and HTML.

The application starts with ordinary concrete classes, a delivery-pricing
`switch`, and two independent receipt exporters. Neither Strategy nor Template
Method is implemented.

The `strategy` and `template` packages each contain a README that outlines how
to complete their pattern.

The default job is 40 pages per copy, three copies, with standard delivery:

```text
Campus Print Shop | P-1042
Pages: 120
Delivery: STANDARD
Printing: $12.00
Delivery fee: $5.00
Total: $17.00
Wrote build/receipts/receipt.txt
Wrote build/receipts/receipt.html
```

## Existing rules

All money is stored as integer cents. There is no sales tax in this fictional
shop. Every page is black and white; printing costs 10 cents per page per copy.

| Delivery | Fee                                                        |
|----------|------------------------------------------------------------|
| Pickup   | Free                                                       |
| Standard | $5.00; free when printing alone costs at least $20.00      |
| Rush     | $10.00 plus $0.05 for every printed page, including copies |

The sample job totals $12.00 with pickup, $17.00 with standard delivery, and
$28.00 with rush delivery. Rush does not receive the standard-delivery waiver.

Each export checks its inputs and filename extension, calculates a quote,
renders the receipt, creates missing parent directories, writes UTF-8 content,
and returns the quote. HTML escapes customer-provided text. Output uses LF
newlines on every operating system; I/O failures reach the caller.

## Read the code

| Class                 | Package    | Responsibility                                                      |
|-----------------------|------------|---------------------------------------------------------------------|
| `PrintJob`            | `util`     | Validated job data and total page count                             |
| `Money`               | `util`     | Display nonnegative prices in dollars and cents                     |
| `DeliveryMethod`      | `strategy` | The three available delivery choices                                |
| `QuoteCalculator`     | `strategy` | Printing price and delivery-pricing branches                        |
| `Quote`               | `strategy` | Calculated amounts and total                                        |
| `TextReceiptExporter` | `template` | Complete text-export workflow                                       |
| `HtmlReceiptExporter` | `template` | Complete HTML-export workflow                                       |
