# Strategy Phase — 25 Points

Suggested time: **40 minutes**

Implement interchangeable delivery-estimation behavior using the Strategy pattern.

## Files

- `IDeliveryEstimateStrategy.java`
- `StandardDeliveryStrategy.java`
- `ExpressDeliveryStrategy.java`
- `DeliveryService.java`

Do not add any other class or interface.

## Strategy abstraction

In `IDeliveryEstimateStrategy`, define the **PRIMARY/ABSTRACT** operation named `estimateDays`.

The operation:

- returns an `int` representing the estimated number of delivery days;
- receives a `double weightPounds`; and
- receives a `boolean fragile`.

The two concrete strategy classes must establish the appropriate inheritance relationship with `IDeliveryEstimateStrategy` and implement that operation.

## Standard delivery formula

1. Begin with `5` days.
2. Add `2` days when `weightPounds > 20.0`.
3. Add `1` day when `fragile` is `true`.

Examples:

| Weight | Fragile | Result |
|-------:|:-------:|-------:|
| `10.0` | `false` |    `5` |
| `25.0` | `false` |    `7` |
| `10.0` | `true`  |    `6` |
| `25.0` | `true`  |    `8` |

## Express delivery formula

1. Begin with `2` days.
2. Add `1` day when `weightPounds > 20.0`.
3. The fragile setting does not change an express estimate.

Examples:

| Weight | Fragile | Result |
|-------:|:-------:|-------:|
| `10.0` | `false` |    `2` |
| `25.0` | `false` |    `3` |
| `10.0` | `true`  |    `2` |
| `25.0` | `true`  |    `3` |

## DeliveryService context

Complete `DeliveryService` so that it:

- declares its current strategy using the Strategy abstraction, not either concrete class.
- provides a public constructor that receives exactly one initial strategy through the abstraction.
- provides a public method named `setStrategy` that returns `void` and receives exactly one replacement strategy through the abstraction.
- delegates `estimateDelivery` to the current strategy instead of duplicating either calculation.

Preconditions may be assumed. No null checking or exception handling is required.

## Restrictions

- Do not change the supplied `estimateDelivery` signature.
- Do not declare the context field, constructor parameter, or `setStrategy` parameter using a concrete strategy type.
- Do not add conditional logic to `DeliveryService` that chooses or reproduces a concrete strategy formula.
- Do not add another class or interface.

## Verification

From the project root:

```bash
./gradlew verifyStrategy
```
