# Factory Method · Animal orders

Factory Method gives the client a shared operation for creating products.
The concrete factory supplies the product for that request.

Use the supplied `AbsAnimal`, `Cat`, and `Fish` models to fill the two orders
in `Q1Driver`. The same factory variable should serve both orders as the
driver switches which factory it uses. Each animal should receive its name.

The driver and tests use `AbsAnimalFactory` (an abstract class), `CatFactory`,
and `FishFactory` in the `Factories` package. The shared operation is
`AbsAnimal make(String name)`.

Run `./gradlew runFactory` to see both orders filled. Use
`./gradlew test --tests '*FactoryTest'` to check this exercise.
