package Question2_Observer;

import Question2_Observer.Subject.Message;

public class Q2_Driver {
    public static void main(String[] args) {
        Message messageSubject = new Message("Hello World");

        // TODO: Start with both displays subscribed.
        System.out.println("Simulate receiving a new message:");
        messageSubject.messageReceived("Hello Observer Pattern");

        // TODO: Switch to Morse code only.
        System.out.println("\nSimulate receiving another new message:");
        messageSubject.messageReceived("Design Patterns are useful");

        // TODO: Switch to binary only.
        System.out.println("\nSimulate receiving another new message:");
        messageSubject.messageReceived("Final Message");
    }
}
