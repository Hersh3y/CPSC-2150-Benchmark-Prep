package Q1_Factory.Factories;

import Q1_Factory.Models.IComputer;
import Q1_Factory.Models.Mac;

public class MacFactory implements IComputerFactory {
  @Override
  public IComputer makeComputer(String modelNumber) {
    return new Mac(modelNumber);
  }
}
