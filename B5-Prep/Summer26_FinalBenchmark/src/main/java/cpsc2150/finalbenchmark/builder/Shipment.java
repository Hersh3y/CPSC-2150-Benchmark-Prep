package cpsc2150.finalbenchmark.builder;

/**
 * An immutable description of one shipment.
 *
 * @invariant trackingNumber != null AND destinationZip != null AND weightPounds >= 0.0
 */
public final class Shipment {

  private final String trackingNumber;
  private final String destinationZip;
  private final double weightPounds;
  private final boolean fragile; 

  private Shipment(Builder builder) {
    trackingNumber = builder.trackingNumber;
    destinationZip = builder.destinationZip;
    weightPounds = builder.weightPounds;
    fragile = builder.fragile;
  }

  /**
   * @return this shipment's tracking number
   * @post getTrackingNumber = trackingNumber AND this is unchanged
   */
  public String getTrackingNumber() {
    return trackingNumber;
  }

  /**
   * @return this shipment's destination ZIP code
   * @post getDestinationZip = destinationZip AND this is unchanged
   */
  public String getDestinationZip() {
    return destinationZip;
  }

  /**
   * @return this shipment's weight in pounds
   * @post getWeightPounds = weightPounds AND this is unchanged
   */
  public double getWeightPounds() {
    return weightPounds;
  }

  /**
   * @return true when this shipment contains fragile items
   * @post isFragile = fragile AND this is unchanged
   */
  public boolean isFragile() {
    return fragile;
  }

  /**
   * Builds immutable Shipment objects.
   *
   * @invariant trackingNumber != null AND destinationZip != null AND weightPounds >= 0.0
   *     <p><a href="https://refactoring.guru/design-patterns/builder">The Almighty Racoon
   *     Speaks...</a>
   */
  public static class Builder {

    private final String trackingNumber;

    // TODO: Replace these starter values with the documented Builder defaults.
    private String destinationZip = "";
    private double weightPounds = -1.0;
    private boolean fragile = true;

    /**
     * Creates a Builder for the required tracking number and initializes every optional value to
     * its documented default.
     *
     * @param trackingNumber the required shipment tracking number
     * @pre trackingNumber != null
     * @post this.trackingNumber = trackingNumber AND this.destinationZip = "29631" AND
     *     this.weightPounds = 0.0 AND this.fragile = false
     */
    public Builder(String trackingNumber) {
      // TODO: Initialize the Builder according to the contract.
      this.trackingNumber = "";
    }

    /**
     * Replaces the destination ZIP code stored by this Builder.
     *
     * @param destinationZip the destination ZIP code to store
     * @return this Builder
     * @pre destinationZip != null
     * @post this.destinationZip = destinationZip AND destinationZip(destinationZip) = this AND
     *     this.trackingNumber = #this.trackingNumber AND this.weightPounds = #this.weightPounds AND
     *     this.fragile = #this.fragile
     */
    public Builder destinationZip(String destinationZip) {
      // TODO: Implement according to the contract. Remove the 'return null;' statement when you've
      //  done so.
      return null;
    }

    /**
     * Replaces the weight stored by this Builder.
     *
     * @param weightPounds the shipment weight in pounds
     * @return this Builder
     * @pre weightPounds >= 0.0
     * @post this.weightPounds = weightPounds AND weightPounds(weightPounds) = this AND
     *     this.trackingNumber = #this.trackingNumber AND this.destinationZip = #this.destinationZip
     *     AND this.fragile = #this.fragile
     */
    public Builder weightPounds(double weightPounds) {
      // TODO: Implement according to the contract. Remove the 'return null;' statement when you've
      //  done so.
      return null;
    }

    /**
     * Replaces the fragile setting stored by this Builder.
     *
     * @param fragile whether the shipment contains fragile items
     * @return this Builder
     * @post this.fragile = fragile AND fragile(fragile) = this AND this.trackingNumber =
     *     #this.trackingNumber AND this.destinationZip = #this.destinationZip AND this.weightPounds
     *     = #this.weightPounds
     */
    public Builder fragile(boolean fragile) {
      // TODO: Implement according to the contract. Remove the 'return null;' statement when you've
      //  done so.
      return null;
    }

    /**
     * Creates a new Shipment containing a snapshot of this Builder's current values.
     *
     * @return a new Shipment containing this Builder's values
     * @post build.getTrackingNumber() = trackingNumber AND build.getDestinationZip() =
     *     destinationZip AND build.getWeightPounds() = weightPounds AND build.isFragile() = fragile
     *     AND future changes to this Builder do not change build AND this is unchanged
     */
    public Shipment build() {
      // TODO: Implement according to the contract. Remove the 'return null;' statement when you've
      //  done so.
      return null;
    }
  }
}
