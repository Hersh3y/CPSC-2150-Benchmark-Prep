# Observer Phase — 15 Points

Suggested time: **20 minutes**

Complete the Observer implementation used to track shipment status changes.

## Files that are already complete

Do not modify:

- `ShipmentStatus.java`
- `IShipmentObserver.java`

`IShipmentObserver` already defines the callback that every concrete observer must implement.

## Concrete observers

Complete both concrete observer classes:

- `CustomerNotifier`
- `DeliveryLogger`

For each class:

1. Establish the appropriate inheritance relationship with `IShipmentObserver`.
2. Implement the supplied `update` method according to its Javadoc contract.

`CustomerNotifier` stores the most recent message in this exact format (the contract gives you this format too...):

```text
Shipment <trackingNumber> changed from <previousStatus> to <newStatus>
```

`DeliveryLogger` increments its update count by one and stores the new status.

## ShipmentTracker subject

Complete these supplied methods in `ShipmentTracker`:

- `addObserver`
- `removeObserver`
- `updateStatus`

Required behavior:

- An observer already registered is not registered again.
- Removing an observer that is not registered has no effect.
- Updating to the current status has no effect and sends no notification.
- For a real status change, the tracker changes its own status before notifying observers.
- Every registered observer is notified exactly once.
- Each callback receives the tracker's tracking number, the previous status, and the new status.

The observers are stored in a `Set`. A set, which is the interface that the class HashSet uses, is very similar to a list
but does not store duplicate values. [HashSet Javadocs.](https://docs.oracle.com/en/java/javase/25/docs/api/java.base/java/util/HashSet.html)

Preconditions may be assumed. No null checking or exception handling is required.

## Restrictions

- Do not modify the supplied constructor, getters, callback signatures, package declarations, or enum values.
- Do not replace the supplied observer Set with another collection type.
- Do not add another class or interface.

## Verification

From the project root:

```bash
./gradlew verifyObserver
```
