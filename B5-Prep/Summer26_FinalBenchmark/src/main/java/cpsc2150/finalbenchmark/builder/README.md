# Builder Phase — 10 Points

Suggested time: **15 minutes**

Complete the nested `Shipment.Builder` class in `Shipment.java`. The outer `Shipment` class is already defined and must not be changed.

## Required construction behavior

The Builder constructor receives the only required value:

- `trackingNumber`

All other values begin with these defaults:

- `destinationZip`: `"29631"`
- `weightPounds`: `0.0`
- `fragile`: `false`

The supplied builder methods must:

- store their supplied value;
- return the same Builder object so calls can be chained; and
- leave all unrelated builder values unchanged.

`build()` returns a new `Shipment` containing a snapshot of the Builder's current values. A Shipment already created by `build()` must not change if the Builder is modified and reused later.

Preconditions in the contracts may be assumed. You are not required to add exception handling or validation.

## Restrictions

- Edit only the nested `Builder` class.
- Do not change the outer `Shipment` fields, constructor, getters, class name, package, or supplied method signatures.
- Do not add another class.

## Verification

From the project root:

```bash
./gradlew verifyBuilder
```
