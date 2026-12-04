package edu.example.printshop.strategy.strategies;

import edu.example.printshop.util.PrintJob;

public class PickupStrategy implements IDeliveryStrategy{
  @Override
  public int calculate(PrintJob job) {
    return 0;
  }
}
