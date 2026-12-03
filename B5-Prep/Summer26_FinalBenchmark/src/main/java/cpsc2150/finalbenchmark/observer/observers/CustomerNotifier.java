package cpsc2150.finalbenchmark.observer.observers;

import cpsc2150.finalbenchmark.observer.ShipmentStatus;

/** Stores the most recent customer-facing shipment notification. */
//TODO: Establish the required inheritance relationship.
public class CustomerNotifier {

  private String lastNotification = "";

  /**
   * @return the most recently stored notification, or the empty String when no notification has
   *     been received
   * @post getLastNotification = lastNotification AND this is unchanged
   */
  public String getLastNotification() {
    return lastNotification;
  }

  /**
   * Replaces the stored notification with a description of this status change.
   *
   * @param trackingNumber the tracked shipment's identifier
   * @param previousStatus the status before the change
   * @param newStatus the status after the change
   * @pre trackingNumber != null AND previousStatus != null AND newStatus != null AND previousStatus
   *     != newStatus
   * @post lastNotification = "Shipment " + trackingNumber + " changed from " + previousStatus + "
   *     to " + newStatus
   */
  public void update(
      String trackingNumber, ShipmentStatus previousStatus, ShipmentStatus newStatus) {
    // TODO: Implement according to the contract.
  }
}
