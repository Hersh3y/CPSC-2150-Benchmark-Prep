package Q1_Factory.Factories;

import Q1_Factory.Models.IComputer;

public interface IComputerFactory {
  IComputer makeComputer(String modelNumber);
}
