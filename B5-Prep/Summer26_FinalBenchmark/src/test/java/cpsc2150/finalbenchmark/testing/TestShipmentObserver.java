package cpsc2150.finalbenchmark.testing;

import org.junit.jupiter.api.Test;

import cpsc2150.finalbenchmark.observer.ShipmentTracker;
import cpsc2150.finalbenchmark.observer.ShipmentStatus;
import cpsc2150.finalbenchmark.observer.observers.IShipmentObserver;
import cpsc2150.finalbenchmark.observer.observers.CustomerNotifier;
import cpsc2150.finalbenchmark.observer.observers.DeliveryLogger;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.fail;

public class TestShipmentObserver {

    @Test
    void test_UpdateStatus_notifiesRegisteredCustomerNotifier() {
        // TODO: Implement this test according to TEST_PLAN.md.
        // TODO: Remove the fail call after implementing the test.
        fail("TODO: Test not implemented.");
    }

    @Test
    void test_UpdateStatus_updatesRegisteredDeliveryLogger() {
        // TODO: Implement this test according to TEST_PLAN.md.
        // TODO: Remove the fail call after implementing the test.
        fail("TODO: Test not implemented.");
    }

    @Test
    void test_RemoveObserver_preventsFutureNotification() {
        // TODO: Implement this test according to TEST_PLAN.md.
        // TODO: Remove the fail call after implementing the test.
        fail("TODO: Test not implemented.");
    }

    @Test
    void test_AddObserver_ignoresDuplicateRegistration() {
        // TODO: Implement this test according to TEST_PLAN.md.
        // TODO: Remove the fail call after implementing the test.
        fail("TODO: Test not implemented.");
    }

    @Test
    void test_UpdateStatus_ignoresRepeatedStatus() {
        // TODO: Implement this test according to TEST_PLAN.md.
        // TODO: Remove the fail call after implementing the test.
        fail("TODO: Test not implemented.");
    }
}
