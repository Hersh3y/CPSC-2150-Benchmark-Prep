package Question2_Observer;

import Question2_Observer.Observers.IObserver;
import Question2_Observer.Subject.Message;
import Question2_Observer.Util.BinaryConverter;
import Question2_Observer.Util.MorseCodeConverter;
import org.junit.jupiter.api.Test;

import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static testsupport.Checks.consoleLines;
import static testsupport.Checks.studentClass;

class ObserverTest {
    @Test
    void displaysFollowChangesToTheSubscriptionList() throws ReflectiveOperationException {
        Method update = IObserver.class.getMethod("update", String.class);
        assertTrue(IObserver.class.isInterface(), "IObserver should be an interface");
        assertEquals(void.class, update.getReturnType());
        assertTrue(Modifier.isAbstract(update.getModifiers()), "Declare a shared abstract update callback");

        Message subject = new Message("Welcome");
        IObserver morse = newDisplay("MorseCodeObserver", subject);
        IObserver binary = newDisplay("BinaryObserver", subject);

        assertEquals(List.of(), consoleLines(() -> subject.messageReceived("Wait")));

        subject.addObserver(morse);
        subject.addObserver(binary);
        assertDisplays(consoleLines(() -> subject.messageReceived("SOS")),
                MorseCodeConverter.convertToMorseCode("SOS"), BinaryConverter.convertToBinary("SOS"));

        subject.removeObserver(binary);
        assertDisplays(consoleLines(() -> subject.messageReceived("Go now")),
                MorseCodeConverter.convertToMorseCode("Go now"));

        subject.removeObserver(morse);
        assertEquals(List.of(), consoleLines(() -> subject.messageReceived("Stand by")));

        subject.addObserver(binary);
        assertDisplays(consoleLines(() -> subject.messageReceived("Ready")),
                BinaryConverter.convertToBinary("Ready"));
    }

    @Test
    void driverSwitchesFromBothDisplaysToMorseThenBinary() {
        List<String> updates = consoleLines(() -> Q2_Driver.main(new String[0])).stream()
                .filter(line -> !line.isBlank() && !line.startsWith("Simulate"))
                .toList();

        assertEquals(4, updates.size());
        assertDisplays(updates.subList(0, 2),
                MorseCodeConverter.convertToMorseCode("Hello Observer Pattern"),
                BinaryConverter.convertToBinary("Hello Observer Pattern"));
        assertDisplays(updates.subList(2, 3), MorseCodeConverter.convertToMorseCode("Design Patterns are useful"));
        assertDisplays(updates.subList(3, 4), BinaryConverter.convertToBinary("Final Message"));
    }

    private IObserver newDisplay(String name, Message subject) throws ReflectiveOperationException {
        Class<?> display = studentClass("Question2_Observer.Observers." + name);
        assertTrue(IObserver.class.isAssignableFrom(display), name + " should implement IObserver");
        return display.asSubclass(IObserver.class).getConstructor(Message.class).newInstance(subject);
    }

    private void assertDisplays(List<String> lines, String... encodings) {
        assertEquals(encodings.length, lines.size(), "Expected one line per subscribed display");
        for (String encoding : encodings) {
            assertTrue(lines.stream().anyMatch(line -> line.contains(encoding)), "Missing display of " + encoding);
        }
    }
}
