package com.clinic.util;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.FormatStyle;

/**
 * Utility class for date formatting operations.
 * Demonstrates: Utility class design
 */
public class DateUtils {

    private static final DateTimeFormatter DEFAULT_FORMATTER = DateTimeFormatter.ofLocalizedDate(FormatStyle.MEDIUM);

    private static final DateTimeFormatter ISO_FORMATTER = DateTimeFormatter.ISO_LOCAL_DATE;

    private static final DateTimeFormatter DISPLAY_FORMATTER = DateTimeFormatter.ofPattern("yyyy-MM-dd");

    private DateUtils() {
        // Private constructor to prevent instantiation
    }

    /**
     * Format a date using the default locale format
     * 
     * @param date The date to format
     * @return Formatted date string
     */
    public static String format(LocalDate date) {
        if (date == null) {
            return "";
        }
        return date.format(DEFAULT_FORMATTER);
    }

    /**
     * Format a date using ISO format
     * 
     * @param date The date to format
     * @return Formatted date string
     */
    public static String formatIso(LocalDate date) {
        if (date == null) {
            return "";
        }
        return date.format(ISO_FORMATTER);
    }

    /**
     * Format a date using custom display format
     * 
     * @param date The date to format
     * @return Formatted date string
     */
    public static String formatDisplay(LocalDate date) {
        if (date == null) {
            return "";
        }
        return date.format(DISPLAY_FORMATTER);
    }

    /**
     * Parse a date string using ISO format
     * 
     * @param dateString The date string to parse
     * @return LocalDate object
     */
    public static LocalDate parseIso(String dateString) {
        if (dateString == null || dateString.isEmpty()) {
            return null;
        }
        return LocalDate.parse(dateString, ISO_FORMATTER);
    }

    /**
     * Parse a date string using display format
     * 
     * @param dateString The date string to parse
     * @return LocalDate object
     */
    public static LocalDate parseDisplay(String dateString) {
        if (dateString == null || dateString.isEmpty()) {
            return null;
        }
        return LocalDate.parse(dateString, DISPLAY_FORMATTER);
    }

    /**
     * Check if a date is in the future
     * 
     * @param date The date to check
     * @return true if the date is in the future
     */
    public static boolean isFuture(LocalDate date) {
        if (date == null) {
            return false;
        }
        return date.isAfter(LocalDate.now());
    }

    /**
     * Check if a date is in the past
     * 
     * @param date The date to check
     * @return true if the date is in the past
     */
    public static boolean isPast(LocalDate date) {
        if (date == null) {
            return false;
        }
        return date.isBefore(LocalDate.now());
    }

    /**
     * Get the minimum allowed date (not in the past)
     * 
     * @return LocalDate representing today
     */
    public static LocalDate getMinDate() {
        return LocalDate.now();
    }
}