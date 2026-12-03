package cpsc2150.finalbenchmark.observer.observers;

import cpsc2150.finalbenchmark.observer.ShipmentStatus;

/** Defines the callback required of shipment-status observers. */
public interface IShipmentObserver {

  /**
   * Responds to one shipment status change.
   *
   * @param trackingNumber the tracked shipment's identifier
   * @param previousStatus the status before the change
   * @param newStatus the status after the change
   * @pre trackingNumber != null AND previousStatus != null AND newStatus != null AND previousStatus
   *     != newStatus
   * @post the concrete observer's externally visible state reflects this status change according to
   *     its concrete update contract
   */
  void update(String trackingNumber, ShipmentStatus previousStatus, ShipmentStatus newStatus);
}
