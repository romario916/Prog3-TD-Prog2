package com.example;

import java.time.Instant;

public class GradeHistoryEntry {
    double value;
     Instant timestamp;
     String motif;

    // constructeur

    public GradeHistoryEntry(String motif, Instant timestamp, double value) {
        this.motif = motif;
        this.timestamp = timestamp;
        this.value = value;
    }

    //getters

    public double getValue() {
        return value;
    }

    public Instant getTimestamp() {
        return timestamp;
    }

    public String getMotif() {
        return motif;
    }
}
