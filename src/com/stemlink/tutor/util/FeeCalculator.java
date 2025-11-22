package com.stemlink.tutor.util;

import com.stemlink.tutor.constants.PlatformConstants;

public final class FeeCalculator {

    private FeeCalculator() {}

    /**
     * bookingType: "STANDARD", "URGENT", "GROUP"
     */
    public static double calculateBaseFee(String bookingType, int hours) {
        if (bookingType == null) throw new IllegalArgumentException("bookingType required");
        double ratePerHour = PlatformConstants.STANDARD_HOURLY_RATE;

        switch (bookingType.toUpperCase()) {
            case "STANDARD":
                ratePerHour = PlatformConstants.STANDARD_HOURLY_RATE;
                break;
            case "URGENT":
                ratePerHour = PlatformConstants.STANDARD_HOURLY_RATE * PlatformConstants.URGENT_MULTIPLIER;
                break;
            case "GROUP":
                ratePerHour = PlatformConstants.STANDARD_HOURLY_RATE * PlatformConstants.GROUP_DISCOUNT;
                break;
            default:
                throw new IllegalArgumentException("Unknown booking type: " + bookingType);
        }
        return ratePerHour * hours;
    }

    public static double calculatePlatformFee(double baseFee) {
        return baseFee * PlatformConstants.PLATFORM_FEE_PERCENTAGE;
    }

    public static double calculateTotal(String bookingType, int hours) {
        double base = calculateBaseFee(bookingType, hours);
        return base + calculatePlatformFee(base);
    }
}
