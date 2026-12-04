For this package, you need to refactor the delivery-pricing in `QuoteCalculator` into the
Strategy pattern.

If you need a refresher on the pattern, read up on it here:
https://refactoring.guru/design-patterns/strategy

There are 3 provided files. `DeliveryMethod.java` and `Quote.java` don't need any kind of
modification, but it might help to familiarize yourself with them. `QuoteCalculator.java` is
where your work begins. As the strategy pattern states, our goal is to find a common behavior
(something that a class is doing in multiple ways) and separate it out into children of an abstraction.

TODO: 1. Create your abstract strategy called `IDeliveryStrategy` in this package that follows the Strategy Pattern's
logic. It should only define one primary method, and the name of that method is ultimately up to you.

TODO: 2. Create a concrete strategy for each algorithm you're trying to factor out. They need to be
named `PickupStrategy`, `StandardStrategy`, and `RushStrategy`, since the tests in `QuoteCalculatorTest`
construct them directly.

TODO: 3. Rework `QuoteCalculator` so it delegates its pricing to your strategies. This involves creating
a private instance variable of the abstract strategy type, and defining a new parameterized constructor
so we can set that strategy.

TODO: 4. Go back to `QuoteCalculatorTest` and follow the TODO at the bottom of the class: uncomment
the three strategy tests to make sure it works. They must all pass.
