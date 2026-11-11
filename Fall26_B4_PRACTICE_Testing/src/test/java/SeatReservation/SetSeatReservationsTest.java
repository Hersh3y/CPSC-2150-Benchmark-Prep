package SeatReservation;

import cpsc2150.SeatReservation.models.ArraySeatReservations;
import cpsc2150.SeatReservation.models.ISeatReservations;
import cpsc2150.SeatReservation.models.SetSeatReservations;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.EnumSource;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class SetSeatReservationsTest {
  @Test
  void TestIsSoldOutFullVenue() {
    // arrange
    ISeatReservations sr = new SetSeatReservations();
    for (int i = 0; i < sr.getSeatCount(); i++) {
      sr.reserveSeat(i);
    }
    // act
    boolean result = sr.isSoldOut();
    // assert
    assertTrue(result);
  }

  @Test
  void Test_IsReserved_DefaultVenue_False() {
    // arrange
    ISeatReservations sr = new SetSeatReservations();
    // act
    boolean result = sr.isReserved(0);
    // assert
    assertFalse(result);
  }

  @Test
  void Test_CancelReservation_NonReservedSeat() {
    // arrange
    ISeatReservations sr = new SetSeatReservations();
    // act
    boolean result = sr.cancelReservation(0);
    // assert
    assertFalse(result);
  }

  @Test
  void Test_ReserveFirstAvailable_FullVenue_3Seats() {
    // arrange
    ISeatReservations sr = new SetSeatReservations(3);
    for (int i = 0; i < sr.getSeatCount(); i++) {
      sr.reserveSeat(i);
    }
    // act
    int result = sr.reserveFirstAvailable();
    // assert
    assertEquals(-1, result);
  }

  @Test
  void Test_GetAvailableSeatCount_AllSeatAvail_DefaultVenueSize() {
    // arrange
    ISeatReservations sr = new SetSeatReservations();
    // act
    int result = sr.getAvailableSeatCount();
    // assert
    assertEquals(5, result);
  }
}