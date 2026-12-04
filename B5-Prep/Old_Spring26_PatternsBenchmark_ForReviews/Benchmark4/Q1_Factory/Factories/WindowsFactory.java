package Q1_Factory.Factories;

import Q1_Factory.Models.IComputer;
import Q1_Factory.Models.Windows;

public class WindowsFactory implements IComputerFactory{
  @Override
  public IComputer makeComputer(String modelNumber) {
    return new Windows(modelNumber);
  }
}
