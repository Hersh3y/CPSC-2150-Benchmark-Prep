package Question1_Factory.Factories;

import Question1_Factory.Models.AbsAnimal;
import Question1_Factory.Models.Cat;

public class CatFactory extends AbsAnimalFactory {
  @Override
  public AbsAnimal make(String name) {
    return new Cat(name);
  }
}
