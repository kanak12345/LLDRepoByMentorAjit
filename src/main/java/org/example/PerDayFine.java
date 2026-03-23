package org.example;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

public class PerDayFine implements FineStrategy{
    @Override
    public double calculateFine(LocalDate dueDate, LocalDate returnDate) {
        long daysLate =  ChronoUnit.DAYS.between(dueDate, returnDate);
        if (daysLate <= 0) return 0;       // ✅ on time = no fine!
        return daysLate * 10;
    }
}
