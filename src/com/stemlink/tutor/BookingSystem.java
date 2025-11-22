package com.stemlink.tutor;

import com.stemlink.tutor.constants.PlatformConstants;
import com.stemlink.tutor.model.Booking;
import com.stemlink.tutor.model.Mentor;
import com.stemlink.tutor.model.Student;
import com.stemlink.tutor.model.Subject;
import com.stemlink.tutor.util.BookingValidator;
import com.stemlink.tutor.util.FeeCalculator;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public class BookingSystem {

    private static final List<Student> students = new ArrayList<>();
    private static final List<Mentor> mentors = new ArrayList<>();
    private static final List<Subject> subjects = new ArrayList<>();
    private static final List<Booking> bookings = new ArrayList<>();

    public static void main(String[] args) {
        System.out.println("╔════════════════════════════════════════╗");
        System.out.println("║   STEM Link Tutor Booking System       ║");
        System.out.println("╚════════════════════════════════════════╝\n");

        initializeSubjects();
        registerUsers();
        createBookings();
        displayStatistics();
    }

    // ------------------------------------------------------------
    // SUBJECT REGISTRATION
    // ------------------------------------------------------------
    private static void initializeSubjects() {
        System.out.println("📚 Initializing subjects...");
        subjects.add(new Subject("JAVA-01", "Core Java OOP", 40, "PROGRAMMING"));
        System.out.println("  ✅ Added: " + subjects.get(subjects.size() - 1));

        subjects.add(new Subject("SPR-01", "Spring Boot Basics", 32, "PROGRAMMING"));
        System.out.println("  ✅ Added: " + subjects.get(subjects.size() - 1));

        subjects.add(new Subject("DB-01", "Database Design", 24, "DATABASE"));
        System.out.println("  ✅ Added: " + subjects.get(subjects.size() - 1));

        subjects.add(new Subject("REACT-01", "React Fundamentals", 36, "WEB"));
        System.out.println("  ✅ Added: " + subjects.get(subjects.size() - 1));

        subjects.add(new Subject("DSA-01", "Data Structures & Algorithms", 48, "PROGRAMMING"));
        System.out.println("  ✅ Added: " + subjects.get(subjects.size() - 1));
    }

    // ------------------------------------------------------------
    // USER REGISTRATION
    // ------------------------------------------------------------
    private static void registerUsers() {
        System.out.println("\n👥 Registering users...");

        Student s1 = new Student("Alice Johnson", "alice@email.com");
        Student s2 = new Student("Bob Smith", "bob@email.com");
        Student s3 = new Student("Carol White", "carol@email.com");

        students.add(s1);
        students.add(s2);
        students.add(s3);

        System.out.println("  👨‍🎓 Student registered: " + s1);
        System.out.println("  👨‍🎓 Student registered: " + s2);
        System.out.println("  👨‍🎓 Student registered: " + s3);

        Mentor m1 = new Mentor("Dr. Sarah Ahmed", "Java", 2000.0, 4.8);
        Mentor m2 = new Mentor("Prof. John Doe", "Spring Boot", 2500.0, 4.9);
        Mentor m3 = new Mentor("Ms. Emily Chen", "React", 1800.0, 4.7);

        mentors.add(m1);
        mentors.add(m2);
        mentors.add(m3);

        System.out.println();
        System.out.println("  👨‍🏫 Mentor registered: " + m1);
        System.out.println("  👨‍🏫 Mentor registered: " + m2);
        System.out.println("  👨‍🏫 Mentor registered: " + m3);
    }

    // ------------------------------------------------------------
    // BOOKING CREATION
    // ------------------------------------------------------------
    private static void createBookings() {
        System.out.println("\n📅 Creating bookings...");

        attemptBooking(
                students.get(0).getStudentId(),
                mentors.get(0).getMentorId(),
                subjects.get(0).getTitle(),
                LocalDateTime.of(2025, 11, 20, 14, 0),
                2
        );

        attemptBooking(
                students.get(1).getStudentId(),
                mentors.get(1).getMentorId(),
                subjects.get(1).getTitle(),
                LocalDateTime.of(2025, 11, 18, 10, 0),
                3
        );

        attemptBooking(
                students.get(0).getStudentId(),
                mentors.get(2).getMentorId(),
                subjects.get(3).getTitle(),
                LocalDateTime.of(2025, 11, 15, 16, 0),
                5
        );

        attemptBooking(
                students.get(2).getStudentId(),
                mentors.get(2).getMentorId(),
                subjects.get(3).getTitle(),
                LocalDateTime.now().plusDays(4).withHour(15).withMinute(0).withSecond(0).withNano(0),
                2
        );

        attemptBooking(
                students.get(1).getStudentId(),
                mentors.get(0).getMentorId(),
                subjects.get(2).getTitle(),
                LocalDateTime.now().minusDays(1),
                1
        );
    }

    // ------------------------------------------------------------
    // BOOKING ATTEMPT HANDLER
    // ------------------------------------------------------------
    private static void attemptBooking(
            String studentId,
            String mentorId,
            String subject,
            LocalDateTime scheduledTime,
            int duration
    ) {
        System.out.println("\n  Attempting booking:");
        System.out.println("    Student: " + studentId);
        System.out.println("    Mentor: " + mentorId);
        System.out.println("    Subject: " + subject);
        System.out.println("    Time: " + scheduledTime);
        System.out.println("    Duration: " + duration + " hours");

        if (!BookingValidator.isValidBookingTime(scheduledTime)) {
            System.out.println("    ❌ Invalid booking time (must be in future and within "
                    + PlatformConstants.MAX_ADVANCE_BOOKING_DAYS + " days)");
            return;
        }

        if (!BookingValidator.isValidDuration(duration)) {
            System.out.println("    ❌ Invalid duration (must be "
                    + PlatformConstants.MIN_BOOKING_HOURS + "-"
                    + PlatformConstants.MAX_BOOKING_HOURS + " hours)");
            return;
        }

        Booking booking = new Booking(studentId, mentorId, subject, scheduledTime, duration);

        double baseFee = FeeCalculator.calculateBaseFee("STANDARD", duration);
        double platformFee = FeeCalculator.calculatePlatformFee(baseFee);
        double total = baseFee + platformFee;

        booking.setTotalFee(total); // IMPORTANT FIX

        bookings.add(booking);

        System.out.println("    ✅ Booking created: " + booking.getBookingId());
        System.out.println("    💰 Fees - Base: LKR " + baseFee
                + " | Platform: LKR " + platformFee
                + " | Total: LKR " + total);
    }

    // ------------------------------------------------------------
    // STATISTICS
    // ------------------------------------------------------------
    private static void displayStatistics() {
        System.out.println("\n📊 System Statistics");
        System.out.println("═══════════════════════════════════════");

        int totalBookings = bookings.size();

        double totalRevenue = bookings.stream()
                .mapToDouble(Booking::getTotalFee)
                .sum();

        double avgDuration = totalBookings == 0 ? 0 :
                bookings.stream().mapToInt(Booking::getDurationHours)
                        .average().orElse(0.0);

        System.out.println("  Total Students: " + students.size());
        System.out.println("  Total Mentors: " + mentors.size());
        System.out.println("  Total Subjects: " + subjects.size());
        System.out.println("  Total Bookings: " + totalBookings);
        System.out.println("  Total Revenue: LKR " + String.format("%.2f", totalRevenue));
        System.out.println("  Average Duration: " + String.format("%.1f", avgDuration) + " hours");
    }
}
