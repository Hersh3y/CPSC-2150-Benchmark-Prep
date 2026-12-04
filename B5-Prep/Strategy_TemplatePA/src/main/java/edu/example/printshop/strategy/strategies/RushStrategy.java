package edu.example.printshop.strategy.strategies;

import edu.example.printshop.util.PrintJob;

public class RushStrategy implements IDeliveryStrategy {
  @Override
  public int calculate(PrintJob job) {
    return 1_000 + job.totalPages() * 5;
  }
}
