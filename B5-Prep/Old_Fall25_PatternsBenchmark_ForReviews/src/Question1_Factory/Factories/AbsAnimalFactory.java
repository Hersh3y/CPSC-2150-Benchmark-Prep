package Question1_Factory.Factories;
import Question1_Factory.Models.AbsAnimal;

public abstract class AbsAnimalFactory {
  public abstract AbsAnimal make(String name);
}
