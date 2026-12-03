package Question1_Factory.Factories;

import Question1_Factory.Models.AbsAnimal;
import Question1_Factory.Models.Fish;

public class FishFactory extends AbsAnimalFactory {
  @Override
  public AbsAnimal make(String name) {
    return new Fish(name);
  }
}
