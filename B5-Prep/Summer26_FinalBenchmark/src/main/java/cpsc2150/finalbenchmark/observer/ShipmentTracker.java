package cpsc2150.finalbenchmark.observer;

import cpsc2150.finalbenchmark.observer.observers.IShipmentObserver;
import java.util.HashSet;
import java.util.Set;

/**
 * Tracks one shipment's status and notifies registered observers when the status changes. This is
 * effectively the Subject if you want to use Observer terminology...
 *
 * <p><a href="https://refactoring.guru/design-patterns/observer">The Almighty Racoon Speaks...</a>
 *
 * @invariant trackingNumber != null AND status != null AND observers != null
 */
public class ShipmentTracker {

  private final String trackingNumber;
  private ShipmentStatus status;

  /*
   * A Set supports add, remove, and for-each iteration similarly to a List.
   * Unlike a List, it does not store duplicate elements. Calling add with an
   * observer already present has no effect.
   */
  private final Set<IShipmentObserver> observers;

  /**
   * Creates a tracker in the CREATED status with no registered observers.
   *
   * @param trackingNumber the tracked shipment's identifier
   * @pre trackingNumber != null
   * @post this.trackingNumber = trackingNumber AND status = ShipmentStatus.CREATED AND observers is
   *     empty
   */
  public ShipmentTracker(String trackingNumber) {
    this.trackingNumber = trackingNumber;
    status = ShipmentStatus.CREATED;
    observers = new HashSet<>();
  }

  /**
   * @return the tracked shipment's identifier
   * @post getTrackingNumber = trackingNumber AND this is unchanged
   */
  public String getTrackingNumber() {
    return trackingNumber;
  }

  /**
   * @return the current shipment status
   * @post getStatus = status AND this is unchanged
   */
  public ShipmentStatus getStatus() {
    return status;
  }

  /**
   * Registers the supplied observer. Registering an observer already present has no effect.
   *
   * @param observer the observer to register
   * @pre observer != null
   * @post observers = #observers UNION {observer} AND trackingNumber = #trackingNumber AND status =
   *     #status
   */
  public void addObserver(IShipmentObserver observer) {
    // TODO: Implement according to the contract.
  }

  /**
   * Removes the supplied observer. Removing an observer not present has no effect.
   *
   * @param observer the observer to remove
   * @pre observer != null
   * @post observers = #observers - {observer} AND trackingNumber = #trackingNumber AND status =
   *     #status
   */
  public void removeObserver(IShipmentObserver observer) {
    // TODO: Implement according to the contract.
  }

  /**
   * Changes this tracker's status and notifies every registered observer exactly once when the
   * supplied status differs from the current status.
   *
   * @param newStatus the status requested for this tracker
   * @pre newStatus != null
   * @post observers = #observers AND ((newStatus = #status AND status = #status AND every
   *     observer's state is unchanged) OR (newStatus != #status AND status = newStatus AND each
   *     observer in #observers has received exactly one update(trackingNumber, #status,
   *     newStatus)))
   */
  public void updateStatus(ShipmentStatus newStatus) {
    // TODO: Implement according to the contract.
  }
}
