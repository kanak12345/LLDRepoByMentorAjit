package org.example;

import java.time.LocalDate;

public interface FineStrategy {
    double calculateFine(LocalDate dueDate , LocalDate returnDate);
}
