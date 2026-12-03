package cpsc2150.finalbenchmark.observer.observers;

import cpsc2150.finalbenchmark.observer.ShipmentStatus;

/** Records the number of shipment updates received and the most recent status. */
//TODO: Establish the required inheritance relationship.
public class DeliveryLogger {

  private int updateCount = 0;
  private ShipmentStatus lastStatus = ShipmentStatus.CREATED;

  /**
   * @return the number of updates this logger has received
   * @post getUpdateCount = updateCount AND this is unchanged
   */
  public int getUpdateCount() {
    return updateCount;
  }

  /**
   * @return the most recently recorded status
   * @post getLastStatus = lastStatus AND this is unchanged
   */
  public ShipmentStatus getLastStatus() {
    return lastStatus;
  }

  /**
   * Records one additional update and stores its new status.
   *
   * @param trackingNumber the tracked shipment's identifier
   * @param previousStatus the status before the change
   * @param newStatus the status after the change
   * @pre trackingNumber != null AND previousStatus != null AND newStatus != null AND previousStatus
   *     != newStatus
   * @post updateCount = #updateCount + 1 AND lastStatus = newStatus
   */
  public void update(
      String trackingNumber, ShipmentStatus previousStatus, ShipmentStatus newStatus) {
    // TODO: Implement according to the contract.
  }
}
