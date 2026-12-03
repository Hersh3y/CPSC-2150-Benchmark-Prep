package Question1_Factory;

import Question1_Factory.Models.AbsAnimal;
import Question1_Factory.Models.Cat;
import Question1_Factory.Models.Fish;
import org.junit.jupiter.api.Test;

import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static testsupport.Checks.consoleLines;
import static testsupport.Checks.studentClass;

class FactoryTest {
    @Test
    void factoriesShareAnAbstractClassAndCreateNamedAnimals() throws ReflectiveOperationException {
        Class<?> contract = studentClass("Question1_Factory.Factories.AbsAnimalFactory");
        assertTrue(!contract.isInterface() && Modifier.isAbstract(contract.getModifiers()),
                "AbsAnimalFactory should be an abstract class");
        Method make = contract.getMethod("make", String.class);
        assertEquals(AbsAnimal.class, make.getReturnType());
        assertTrue(Modifier.isAbstract(make.getModifiers()), "Declare make as an abstract operation");

        checkFactory(make, "CatFactory", Cat.class, "Miso", "Miso, a cat, created!");
        checkFactory(make, "FishFactory", Fish.class, "Finley", "Finley, a fish, created!");
    }

    @Test
    void driverFillsBothOrders() {
        List<String> animals = consoleLines(() -> Q1Driver.main(new String[0])).stream()
                .filter(line -> line.endsWith("created!"))
                .toList();

        assertEquals(List.of(
                "Buddy, a cat, created!",
                "Bean, a cat, created!",
                "Yoshi, a cat, created!",
                "Banana, a cat, created!",
                "Cannoli, a cat, created!",
                "Nemo, a fish, created!",
                "Dory, a fish, created!",
                "Bubbles, a fish, created!",
                "Marlin, a fish, created!",
                "Gill, a fish, created!"), animals);
    }

    private void checkFactory(Method make, String name, Class<? extends AbsAnimal> product,
                              String animalName, String expected) throws ReflectiveOperationException {
        Class<?> factoryType = studentClass("Question1_Factory.Factories." + name);
        assertTrue(make.getDeclaringClass().isAssignableFrom(factoryType),
                name + " should extend AbsAnimalFactory");
        Object factory = factoryType.getConstructor().newInstance();

        List<String> output = consoleLines(() ->
                assertInstanceOf(product, assertDoesNotThrow(() -> make.invoke(factory, animalName))));
        assertEquals(List.of(expected), output);
    }
}
