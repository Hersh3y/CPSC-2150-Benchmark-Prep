package edu.example.printshop.util;

import java.util.Objects;

public record PrintJob(String jobId, String customerName, int pagesPerCopy, int copies) {
    public PrintJob {
        Objects.requireNonNull(jobId, "jobId");
        Objects.requireNonNull(customerName, "customerName");
        if (jobId.isBlank() || customerName.isBlank()) {
            throw new IllegalArgumentException("Job ID and customer name are required.");
        }
        if (pagesPerCopy < 1 || pagesPerCopy > 10_000) {
            throw new IllegalArgumentException("Pages per copy must be between 1 and 10,000.");
        }
        if (copies < 1 || copies > 1_000) {
            throw new IllegalArgumentException("Copies must be between 1 and 1,000.");
        }
    }

    public int totalPages() {
        return pagesPerCopy * copies;
    }
}
