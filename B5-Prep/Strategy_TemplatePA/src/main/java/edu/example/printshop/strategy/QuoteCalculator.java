package edu.example.printshop.strategy;

import edu.example.printshop.strategy.strategies.IDeliveryStrategy;
import edu.example.printshop.util.PrintJob;
import java.util.Objects;

public final class QuoteCalculator {
    //TODO: Once the pattern is set up, define an instance variable of the abstract strategy
    private IDeliveryStrategy strategy;

    //TODO: once the pattern is set up, define a parameterized constructor, taking in an abstract strategy
    //  and setting it to the instance variable
    public QuoteCalculator(IDeliveryStrategy strategy) {
        this.strategy = strategy;
    }

    public Quote calculate(PrintJob job, DeliveryMethod deliveryMethod) {
        Objects.requireNonNull(job, "job");
        Objects.requireNonNull(deliveryMethod, "deliveryMethod");

        int printingCents = job.totalPages() * 10;
        int deliveryCents = strategy.calculate(job);

        return new Quote(job, printingCents, deliveryCents);
    }
}
