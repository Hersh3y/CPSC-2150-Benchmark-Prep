package Question3_Facade;

import Question3_Facade.Bookstore.BookstoreFacade;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static testsupport.Checks.consoleLines;

class FacadeTest {
    private final BookstoreFacade bookstore = new BookstoreFacade();

    @Test
    void textbookRequestCoordinatesAdoptionOrderPaymentAndReservation() {
        assertEquals(List.of(
                "Confirming adoption of the textbook: Clean Code for use in class.",
                "Ordering the textbook: Clean Code.",
                "Paying $36.5 for the textbook: Clean Code.",
                "Reserving the textbook: Clean Code."),
                consoleLines(() -> bookstore.requestTextbook("Clean Code", 36.5)));
    }

    @Test
    void merchandiseRequestCoordinatesOrderPaymentReservationAndGiftWrapping() {
        assertEquals(List.of(
                "Ordering merchandise: Campus mug.",
                "Paying $12.25 for merchandise: Campus mug.",
                "Reserving merchandise: Campus mug.",
                "Gift wrapping merchandise: Campus mug."),
                consoleLines(() -> bookstore.requestMerchandise("Campus mug", 12.25)));
    }

    @Test
    void cafeVisitCoordinatesReservationOrderPaymentAndCleanup() {
        assertEquals(List.of(
                "Setting table reservation at table number 3.",
                "Ordering a cup of Latte.",
                "Ordering a Scone.",
                "Paying the cafe bill of $7.25.",
                "Cleaning table number 3."),
                consoleLines(() -> bookstore.visitCafe(3, "Latte", "Scone", 7.25)));
    }
}
