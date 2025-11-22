package com.stemlink.tutor.model;

import com.stemlink.tutor.util.IdGenerator;

public final class Mentor {

    private final String mentorId;
    private final String name;
    private final String specialization;
    private final double hourlyRate;
    private final double rating;

    public Mentor(String name, String specialization, double hourlyRate, double rating) {
        this.mentorId = IdGenerator.generateMentorId();
        this.name = name;
        this.specialization = specialization;
        this.hourlyRate = hourlyRate;
        this.rating = rating;
    }

    public String getMentorId() { return mentorId; }
    public String getName() { return name; }
    public String getSpecialization() { return specialization; }
    public double getHourlyRate() { return hourlyRate; }
    public double getRating() { return rating; }

    @Override
    public String toString() {
        return String.format("%s - %s (%s, LKR %.0f/hr, ⭐%.1f)",
                mentorId, name, specialization, hourlyRate, rating);
    }
}
