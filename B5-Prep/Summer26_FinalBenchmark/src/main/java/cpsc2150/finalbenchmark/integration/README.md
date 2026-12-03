# Integration Phase — 10 Points

Suggested time: **20 minutes**

Complete only the method bodies in `DeliveryCoordinator.java`.

This phase connects the public APIs completed in Builder, Strategy, and Observer. It does not introduce another pattern and should not reproduce logic already owned by those phases.

## Required behavior

Use the Javadoc contracts in `DeliveryCoordinator` as the primary specification.

The completed coordinator must:

- store the `DeliveryService` supplied to its constructor;
- create a `Shipment` containing all supplied non-default values;
- estimate a Shipment by passing its weight and fragile setting to `DeliveryService`;
- change future estimation behavior through `IDeliveryEstimateStrategy`;
- create a `ShipmentTracker` using the Shipment's tracking number;
- register both supplied concrete observers with that tracker; and
- delegate status changes to the tracker.

## Restrictions

- Complete only supplied method bodies.
- Do not change fields, imports, method signatures, constructor signatures, package declarations, or Javadoc contracts.
- Do not duplicate Builder defaults, delivery-estimation formulas, observer collection management, or observer callback behavior inside `DeliveryCoordinator`.
- Do not add another class.

## Dependency warning

Integration imports all three pattern APIs. If Builder, Strategy, or Observer has an incompatible or non-compiling API, Integration may also fail to compile. The three pattern phases are still graded independently.

## Verification

From the project root:

```bash
./gradlew verifyIntegration
```
