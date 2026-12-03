package Question2_Observer.Subject;

import Question2_Observer.Observers.IObserver;

import java.util.List;

public class Message {
    private List<IObserver> observers;
    private String message;

    public Message(String initialMessage) {
        // TODO: Set up the subject with its initial message.
    }

    public void addObserver(IObserver observer) {
        // TODO: Register the display for future messages.
    }

    public void removeObserver(IObserver observer) {
        // TODO: End this display's subscription.
    }

    public void messageReceived(String newMessage) {
        // TODO: Save the incoming text and publish the update.
    }

    private void notifyAllObservers() {
        // TODO: Share the current message with the subscribed displays.
    }
}
