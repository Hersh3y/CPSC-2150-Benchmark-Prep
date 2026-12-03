# Facade · Campus bookstore

A facade gives a client a small set of operations for working with a
subsystem. It handles the coordination behind each request.

Read the operations in `Bookstore_SubSystem`, then follow the TODOs in
`BookstoreFacade` to handle textbook requests, merchandise requests, and
café visits. The storefront driver should be able to ask for each service in
a single call.

## Read about Facade

- [Baeldung · Facade Design Pattern in Java](https://www.baeldung.com/java-facade-pattern)
- [GeeksforGeeks · Facade Method Design Pattern in Java](https://www.geeksforgeeks.org/system-design/facade-method-design-pattern-in-java/)
- [Refactoring.Guru · Facade](https://refactoring.guru/design-patterns/facade)

Run `./gradlew runFacade` to see the three requests play out. Use
`./gradlew test --tests '*FacadeTest'` to check the steps and their order.
