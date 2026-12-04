package edu.example.printshop.strategy.strategies;

import edu.example.printshop.util.PrintJob;

public class StandardStrategy implements IDeliveryStrategy{
  @Override
  public int calculate(PrintJob job) {
    int printingCents = job.totalPages() * 10;
    if (printingCents >= 2_000) {
      return 0;
    } else {
      return 500;
    }
  }
}
