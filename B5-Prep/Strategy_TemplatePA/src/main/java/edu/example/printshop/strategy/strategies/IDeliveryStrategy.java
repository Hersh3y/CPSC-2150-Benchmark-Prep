package edu.example.printshop.strategy.strategies;

import edu.example.printshop.util.PrintJob;

public interface IDeliveryStrategy {
  int calculate(PrintJob job);
}
