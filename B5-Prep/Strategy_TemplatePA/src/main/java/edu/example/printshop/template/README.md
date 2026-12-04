For this package, you need to refactor the duplication between `TextReceiptExporter` and
`HtmlReceiptExporter` into the Template Method pattern.

If you need a refresher on the pattern, read up on it here:
https://refactoring.guru/design-patterns/template-method

There are 2 provided files. Both are complete, working exporters, and that's the problem.
As the template pattern states, our goal is to let one abstract class own the parts of the
workflow that never change, while the subclasses supply the parts that do. The interface
above it keeps callers programmed against a contract instead of the skeleton.

TODO: 1. Create your exporter interface called `IReceiptExporter` in this package. It is the
contract the tests program against, so it only needs to promise the one operation callers use.
The tests in `ReceiptExporterTest` refer to your parent interface by this exact name.

TODO: 2. Create your abstract exporter called `AbstractReceiptExporter` in this package that
implements `IReceiptExporter` and follows the Template Method pattern's logic. It should own
the export workflow that never changes, and how you split out the steps that vary between
the two formats is ultimately up to you.

TODO: 3. Create and set up the proper inheritance for `TextReceiptExporter` and `HtmlReceiptExporter`,
extending your abstract exporter and implementing only what is unique to their format.

TODO: 4. Go back to `ReceiptExporterTest` and follow the TODO at the bottom of the class.

TODO: 5. Run the tests to make sure it works. They must all pass.
