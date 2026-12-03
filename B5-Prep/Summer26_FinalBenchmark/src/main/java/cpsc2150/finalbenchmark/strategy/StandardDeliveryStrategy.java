package cpsc2150.finalbenchmark.strategy;

/** Calculates estimates for standard delivery. */
/* TODO: Establish the required inheritance relationship. */
public class StandardDeliveryStrategy implements IDeliveryEstimateStrategy {

  /**
   * Calculates a standard delivery estimate.
   *
   * @param weightPounds the shipment weight in pounds
   * @param fragile whether the shipment contains fragile items
   * @return the standard delivery estimate in days
   * @pre weightPounds >= 0.0
   * @post estimateDays returns the value that follows the formula: Begin with 5 days. Add
   * 2 days when weightPounds > 20.0. Add 1 day when fragile is true.
   */
  // TODO: Implement according to the contract and Strategy README.
  @Override
  public int estimateDays(double weightPounds, boolean fragile) {
    int days = 5;
    if (weightPounds > 20.0) {
      days += 2;
    }
    if (fragile) {
      days += 1;
    }
    return days;
  }
}
