package com.stemlink.tutor.model;

import com.stemlink.tutor.util.IdGenerator;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Objects;

public final class Booking {

    private final String bookingId;
    private final String studentId;
    private final String mentorId;
    private final String subject;
    private final LocalDateTime scheduledTime;
    private final int durationHours;
    private final LocalDateTime createdAt;
    private final String status;

    // ✅ Added fields for fee calculation
    private double baseFee;
    private double platformFee;
    private double totalFee;

    public Booking(String studentId,
                   String mentorId,
                   String subject,
                   LocalDateTime scheduledTime,
                   int durationHours) {

        this.bookingId = IdGenerator.generateBookingId();
        this.studentId = studentId;
        this.mentorId = mentorId;
        this.subject = subject;
        this.scheduledTime = scheduledTime;
        this.durationHours = durationHours;
        this.createdAt = LocalDateTime.now();
        this.status = "PENDING";
    }

    // ---------- GETTERS ----------

    public String getBookingId() { return bookingId; }
    public String getStudentId() { return studentId; }
    public String getMentorId() { return mentorId; }
    public String getSubject() { return subject; }
    public LocalDateTime getScheduledTime() { return scheduledTime; }
    public int getDurationHours() { return durationHours; }
    public LocalDateTime getCreatedAt() { return createdAt; }
    public String getStatus() { return status; }

    // ---------- Fee Getters ----------

    public double getBaseFee() { return baseFee; }
    public double getPlatformFee() { return platformFee; }
    public double getTotalFee() { return totalFee; }

    // ---------- Fee Setters ----------

    public void setBaseFee(double baseFee) { this.baseFee = baseFee; }
    public void setPlatformFee(double platformFee) { this.platformFee = platformFee; }
    public void setTotalFee(double totalFee) { this.totalFee = totalFee; }


    public String getBookingDetails() {
        DateTimeFormatter dtf = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm");
        DateTimeFormatter createdF = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
        return String.format(
                "Booking ID: %s\nStudent: %s | Mentor: %s\nSubject: %s\nScheduled: %s\nDuration: %d hours\nStatus: %s\nCreated: %s\nTotal Fee: LKR %.2f",
                bookingId,
                studentId,
                mentorId,
                subject,
                scheduledTime == null ? "N/A" : scheduledTime.format(dtf),
                durationHours,
                status,
                createdAt.format(createdF),
                totalFee
        );
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Booking)) return false;
        Booking booking = (Booking) o;
        return bookingId.equals(booking.bookingId);
    }

    @Override
    public int hashCode() {
        return Objects.hash(bookingId);
    }
}
