package cpsc2150.finalbenchmark.integration;

import cpsc2150.finalbenchmark.builder.Shipment;
import cpsc2150.finalbenchmark.observer.ShipmentStatus;
import cpsc2150.finalbenchmark.observer.ShipmentTracker;
import cpsc2150.finalbenchmark.observer.observers.CustomerNotifier;
import cpsc2150.finalbenchmark.observer.observers.DeliveryLogger;
import cpsc2150.finalbenchmark.strategy.DeliveryService;
import cpsc2150.finalbenchmark.strategy.IDeliveryEstimateStrategy;

/**
 * Coordinates shipment construction, delivery estimation, and status tracking.
 *
 * @invariant deliveryService != null
 */
public class DeliveryCoordinator {

  private DeliveryService deliveryService;

  /**
   * Creates a coordinator that uses the supplied delivery service.
   *
   * @param service the service used for all delivery estimates
   * @pre service != null
   * @post deliveryService = service
   */
  public DeliveryCoordinator(DeliveryService service) {
    // TODO: Implement according to the contract.
  }

  /**
   * Creates a Shipment containing all supplied values.
   *
   * @param trackingNumber the shipment tracking number
   * @param destinationZip the destination ZIP code
   * @param weightPounds the shipment weight in pounds
   * @param fragile whether the shipment contains fragile items
   * @return a new Shipment containing the supplied values
   * @pre trackingNumber != null AND destinationZip != null AND weightPounds >= 0.0
   * @post createShipment.getTrackingNumber() = trackingNumber AND
   *     createShipment.getDestinationZip() = destinationZip AND createShipment.getWeightPounds() =
   *     weightPounds AND createShipment.isFragile() = fragile
   */
  public Shipment createShipment(
      String trackingNumber, String destinationZip, double weightPounds, boolean fragile) {
    // TODO: Implement according to the contract.
    return null;
  }

  /**
   * Estimates delivery time for the supplied Shipment.
   *
   * @param shipment the Shipment to estimate
   * @return the estimate produced by this coordinator's DeliveryService for the Shipment's weight
   *     and fragile setting
   * @pre shipment != null
   * @post estimateDelivery = deliveryService.estimateDelivery( shipment.getWeightPounds(),
   *     shipment.isFragile()) AND shipment is unchanged
   */
  public int estimateDelivery(Shipment shipment) {
    // TODO: Implement according to the contract.
    return 0;
  }

  /**
   * Replaces the strategy used for future delivery estimates.
   *
   * @param strategy the strategy to use for future estimates
   * @pre strategy != null
   * @post for every valid Shipment s, future calls to estimateDelivery(s) return
   *     strategy.estimateDays( s.getWeightPounds(), s.isFragile()) until the strategy is changed
   *     again
   */
  public void changeDeliveryStrategy(IDeliveryEstimateStrategy strategy) {
    // TODO: Implement according to the contract.
  }

  /**
   * Creates a tracker for the supplied Shipment and registers both supplied observers exactly once.
   *
   * @param shipment the Shipment that will be tracked
   * @param notifier the customer notifier to register
   * @param logger the delivery logger to register
   * @return a new tracker for the supplied Shipment
   * @pre shipment != null AND notifier != null AND logger != null
   * @post beginTracking.getTrackingNumber() = shipment.getTrackingNumber() AND
   *     beginTracking.getStatus() = ShipmentStatus.CREATED AND notifier is registered exactly once
   *     with beginTracking AND logger is registered exactly once with beginTracking
   */
  public ShipmentTracker beginTracking(
      Shipment shipment, CustomerNotifier notifier, DeliveryLogger logger) {
    // TODO: Implement according to the contract.
    return null;
  }

  /**
   * Requests the supplied status change from the supplied tracker.
   *
   * @param tracker the tracker to update
   * @param newStatus the requested status
   * @pre tracker != null AND newStatus != null
   * @post tracker.getStatus() = newStatus AND if newStatus != #tracker.getStatus(), each observer
   *     registered with tracker before this call has responded exactly once according to its
   *     concrete update contract AND if newStatus = #tracker.getStatus(), every observer's state is
   *     unchanged
   */
  public void updateShipmentStatus(ShipmentTracker tracker, ShipmentStatus newStatus) {
    // TODO: Implement according to the contract.
  }
}
