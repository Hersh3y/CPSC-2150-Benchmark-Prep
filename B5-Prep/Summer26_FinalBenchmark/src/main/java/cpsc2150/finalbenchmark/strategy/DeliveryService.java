package cpsc2150.finalbenchmark.strategy;

/**
 * Uses a replaceable strategy to estimate delivery time.
 *
 * @invariant the current delivery-estimation strategy is not null
 *
 * <p><a href="https://refactoring.guru/design-patterns/strategy">The Almighty Racoon Speaks...</a>
 */
public class DeliveryService {

  // TODO: Declare the current strategy instance variable using the appropriate abstraction.
  private IDeliveryEstimateStrategy strategy;

  // TODO: Add the public constructor required by the
  //  Strategy README. The constructor must store the supplied strategy.
  public DeliveryService(IDeliveryEstimateStrategy strategy) {
    this.strategy = strategy;
  }

  // TODO: Add the public setStrategy method required by the Strategy README.
  //  The method must replace the strategy used by future estimates.
  public void setStrategy(IDeliveryEstimateStrategy strategy) {
    this.strategy = strategy;
  }

  /**
   * Returns the estimate produced by the current strategy.
   *
   * @param weightPounds the shipment weight in pounds
   * @param fragile whether the shipment contains fragile items
   * @return the current strategy's estimate
   * @pre weightPounds >= 0.0
   * @post estimateDelivery = currentStrategy.estimateDays(weightPounds, fragile) AND the current
   *     strategy is unchanged
   */
  public int estimateDelivery(double weightPounds, boolean fragile) {
    // TODO: Delegate to the current strategy. Remove the return 0 when finished.
    return strategy.estimateDays(weightPounds, fragile);
  }
}
