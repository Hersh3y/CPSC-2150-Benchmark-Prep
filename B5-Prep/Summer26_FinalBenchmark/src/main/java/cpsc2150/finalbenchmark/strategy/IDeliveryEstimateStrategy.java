package cpsc2150.finalbenchmark.strategy;

/**
 * Defines interchangeable delivery-estimation behavior.
 *
 * <p><a href="https://refactoring.guru/design-patterns/strategy">The Almighty Racoon Speaks...</a>
 */
public interface IDeliveryEstimateStrategy {

  /*
   * TODO: Define the **PRIMARY/ABSTRACT** method named estimateDays according to the
   *    Strategy README.
   */
  int estimateDays(double weightPounds, boolean fragile);
}
