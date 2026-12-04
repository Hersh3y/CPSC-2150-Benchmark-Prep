package edu.example.printshop.strategy;

import edu.example.printshop.util.PrintJob;

public record Quote(PrintJob job, int printingCents, int deliveryCents) {
    public int totalCents() {
        return printingCents + deliveryCents;
    }
}
