package com.stemlink.tutor.util;

import com.stemlink.tutor.constants.PlatformConstants;

import java.time.LocalDateTime;

public final class BookingValidator {

    private BookingValidator() {}

    public static boolean isValidBookingTime(LocalDateTime bookingTime) {
        if (bookingTime == null) return false;
        LocalDateTime now = LocalDateTime.now();
        LocalDateTime max = now.plusDays(PlatformConstants.MAX_ADVANCE_BOOKING_DAYS);
        return bookingTime.isAfter(now) && (bookingTime.isBefore(max) || bookingTime.isEqual(max));
    }

    public static boolean isValidDuration(int hours) {
        return hours >= PlatformConstants.MIN_BOOKING_HOURS &&
                hours <= PlatformConstants.MAX_BOOKING_HOURS;
    }

    public static boolean isSlotAvailable(
            LocalDateTime newStart,
            LocalDateTime newEnd,
            LocalDateTime existingStart,
            LocalDateTime existingEnd
    ) {
        if (newStart == null || newEnd == null || existingStart == null || existingEnd == null) {
            return true;
        }
        boolean overlap = newStart.isBefore(existingEnd) && newEnd.isAfter(existingStart);
        return !overlap;
    }
}
