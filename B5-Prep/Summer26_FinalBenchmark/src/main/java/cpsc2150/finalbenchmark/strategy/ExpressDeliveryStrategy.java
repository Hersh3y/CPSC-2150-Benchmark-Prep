package cpsc2150.finalbenchmark.strategy;

/** Calculates estimates for express delivery. */
public class ExpressDeliveryStrategy implements IDeliveryEstimateStrategy /* TODO: Establish the required inheritance relationship. */ {

  /**
   * Calculates an express delivery estimate.
   *
   * @param weightPounds the shipment weight in pounds
   * @param fragile whether the shipment contains fragile items
   * @return the express delivery estimate in days
   * @pre weightPounds >= 0.0
   * @post estimateDays returns the value that follows the formula: Begin with 2 days. Add
   * 1 day when weightPounds > 20.0 and ignore the fragile setting, as that does not
   * change the estimate with express delivery.
   */
  // TODO: Implement according to the contract and Strategy README.
  @Override
  public int estimateDays(double weightPounds, boolean fragile) {
    int days = 2;
    if (weightPounds > 20.0) {
      days += 1;
    }
    return days;
  }

}
