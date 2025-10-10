package org.hawksoft.j21.examples;

import java.time.*;
import java.time.format.DateTimeFormatter;
import java.time.temporal.ChronoUnit;
import java.time.temporal.TemporalAdjusters;

/**
 * Demonstrates the use of the Java Date-Time API (java.time package).
 */
public class DateTimeAPIDemo {
    public static void main(String[] args) {
        // LocalDate examples
        demonstrateLocalDate();
        
        // LocalTime examples
        demonstrateLocalTime();
        
        // LocalDateTime examples
        demonstrateLocalDateTime();
        
        // Formatting and parsing
        demonstrateFormattingAndParsing();
        
        // Date-time calculations
        demonstrateDateTimeCalculations();
        
        // Common gotchas and edge cases
        demonstrateGotchas();
    }
    
    private static void demonstrateLocalDate() {
        System.out.println("\n=== LocalDate Examples ===");
        
        // Current date
        LocalDate today = LocalDate.now();
        System.out.println("Today's date: " + today);
        
        // Creating specific dates
        LocalDate specificDate = LocalDate.of(2023, Month.DECEMBER, 31);
        System.out.println("Specific date: " + specificDate);
        
        // Creating from day of year
        LocalDate dayOfYear = LocalDate.ofYearDay(2023, 100);
        System.out.println("100th day of 2023: " + dayOfYear);
        
        // Date from epoch day (days since 1970-01-01)
        LocalDate epochDay = LocalDate.ofEpochDay(18000);
        System.out.println("18000 days after epoch: " + epochDay);
        
        // Getting components
        System.out.println("\nComponents of " + today + ":");
        System.out.println("Year: " + today.getYear());
        System.out.println("Month: " + today.getMonth());
        System.out.println("Month value: " + today.getMonthValue());
        System.out.println("Day of month: " + today.getDayOfMonth());
        System.out.println("Day of week: " + today.getDayOfWeek());
        System.out.println("Day of year: " + today.getDayOfYear());
        
        // Date manipulations
        System.out.println("\nDate manipulations:");
        LocalDate tomorrow = today.plusDays(1);
        System.out.println("Tomorrow: " + tomorrow);
        
        LocalDate nextWeek = today.plusWeeks(1);
        System.out.println("Next week: " + nextWeek);
        
        LocalDate nextMonth = today.plusMonths(1);
        System.out.println("Next month: " + nextMonth);
        
        LocalDate nextYear = today.plusYears(1);
        System.out.println("Next year: " + nextYear);
        
        LocalDate yesterday = today.minusDays(1);
        System.out.println("Yesterday: " + yesterday);
        
        // Temporal adjusters
        System.out.println("\nTemporal adjusters:");
        LocalDate firstDayOfMonth = today.with(TemporalAdjusters.firstDayOfMonth());
        System.out.println("First day of month: " + firstDayOfMonth);
        
        LocalDate lastDayOfMonth = today.with(TemporalAdjusters.lastDayOfMonth());
        System.out.println("Last day of month: " + lastDayOfMonth);
        
        LocalDate nextSunday = today.with(TemporalAdjusters.next(DayOfWeek.SUNDAY));
        System.out.println("Next Sunday: " + nextSunday);
    }
    
    private static void demonstrateLocalTime() {
        System.out.println("\n=== LocalTime Examples ===");
        
        // Current time
        LocalTime now = LocalTime.now();
        System.out.println("Current time: " + now);
        
        // Creating specific times
        LocalTime specificTime = LocalTime.of(13, 30, 45);
        System.out.println("Specific time (13:30:45): " + specificTime);
        
        // Time with nanoseconds
        LocalTime preciseTime = LocalTime.of(13, 30, 45, 500000000);
        System.out.println("Precise time (13:30:45.5): " + preciseTime);
        
        // Time from seconds of day
        LocalTime fromSeconds = LocalTime.ofSecondOfDay(43200); // 12 hours in seconds
        System.out.println("12 hours from midnight: " + fromSeconds);
        
        // Getting components
        System.out.println("\nComponents of " + now + ":");
        System.out.println("Hour: " + now.getHour());
        System.out.println("Minute: " + now.getMinute());
        System.out.println("Second: " + now.getSecond());
        System.out.println("Nanosecond: " + now.getNano());
        
        // Time manipulations
        System.out.println("\nTime manipulations:");
        LocalTime oneHourLater = now.plusHours(1);
        System.out.println("One hour later: " + oneHourLater);
        
        LocalTime tenMinutesEarlier = now.minusMinutes(10);
        System.out.println("Ten minutes earlier: " + tenMinutesEarlier);
        
        // Truncating time
        LocalTime truncatedToHour = now.truncatedTo(ChronoUnit.HOURS);
        System.out.println("Truncated to hour: " + truncatedToHour);
    }
    
    private static void demonstrateLocalDateTime() {
        System.out.println("\n=== LocalDateTime Examples ===");
        
        // Current date and time
        LocalDateTime now = LocalDateTime.now();
        System.out.println("Current date and time: " + now);
        
        // Creating from LocalDate and LocalTime
        LocalDate today = LocalDate.now();
        LocalTime currentTime = LocalTime.now();
        LocalDateTime dateTime = LocalDateTime.of(today, currentTime);
        System.out.println("From date and time: " + dateTime);
        
        // Creating specific date-time
        LocalDateTime specificDateTime = LocalDateTime.of(2023, Month.DECEMBER, 31, 23, 59, 59);
        System.out.println("New Year's Eve: " + specificDateTime);
        
        // Converting to/from epoch seconds
        Instant instant = specificDateTime.atZone(ZoneId.systemDefault()).toInstant();
        long epochSeconds = instant.getEpochSecond();
        System.out.println("Epoch seconds: " + epochSeconds);
        
        // Date-time manipulations
        System.out.println("\nDate-time manipulations:");
        LocalDateTime nextWeek = now.plusWeeks(1);
        System.out.println("Next week: " + nextWeek);
        
        LocalDateTime threeHoursEarlier = now.minusHours(3);
        System.out.println("Three hours earlier: " + threeHoursEarlier);
        
        // Extracting date and time parts
        LocalDate dateComponent = now.toLocalDate();
        LocalTime timeComponent = now.toLocalTime();
        System.out.println("Date component: " + dateComponent);
        System.out.println("Time component: " + timeComponent);
    }
    
    private static void demonstrateFormattingAndParsing() {
        System.out.println("\n=== Formatting and Parsing ===");
        
        LocalDateTime now = LocalDateTime.now();
        
        // Predefined formatters
        System.out.println("ISO_LOCAL_DATE: " + now.format(DateTimeFormatter.ISO_LOCAL_DATE));
        System.out.println("ISO_LOCAL_TIME: " + now.format(DateTimeFormatter.ISO_LOCAL_TIME));
        System.out.println("ISO_LOCAL_DATE_TIME: " + now.format(DateTimeFormatter.ISO_LOCAL_DATE_TIME));
        
        // Custom formatters
        DateTimeFormatter customFormatter = DateTimeFormatter.ofPattern("EEEE, MMMM dd, yyyy 'at' hh:mm a");
        System.out.println("Custom format: " + now.format(customFormatter));
        
        // Parsing
        String dateString = "2023-12-25";
        LocalDate parsedDate = LocalDate.parse(dateString);
        System.out.println("Parsed date: " + parsedDate);
        
        String dateTimeString = "2023-12-25T10:15:30";
        LocalDateTime parsedDateTime = LocalDateTime.parse(dateTimeString);
        System.out.println("Parsed date-time: " + parsedDateTime);
        
        // Parsing with custom format
        String customDateString = "December 25, 2023";
        DateTimeFormatter customParser = DateTimeFormatter.ofPattern("MMMM dd, yyyy");
        LocalDate customParsedDate = LocalDate.parse(customDateString, customParser);
        System.out.println("Custom parsed date: " + customParsedDate);
    }
    
    private static void demonstrateDateTimeCalculations() {
        System.out.println("\n=== Date-Time Calculations ===");
        
        LocalDate date1 = LocalDate.of(2023, 1, 1);
        LocalDate date2 = LocalDate.of(2023, 12, 31);
        
        // Period between dates
        Period period = Period.between(date1, date2);
        System.out.println("Period between " + date1 + " and " + date2 + ": " + 
                           period.getYears() + " years, " + 
                           period.getMonths() + " months, " + 
                           period.getDays() + " days");
        
        // Days between dates
        long daysBetween = ChronoUnit.DAYS.between(date1, date2);
        System.out.println("Days between: " + daysBetween);
        
        // Time calculations
        LocalTime time1 = LocalTime.of(9, 0);
        LocalTime time2 = LocalTime.of(17, 30);
        
        // Duration between times
        Duration duration = Duration.between(time1, time2);
        System.out.println("Duration between " + time1 + " and " + time2 + ": " + 
                           duration.toHours() + " hours, " + 
                           duration.toMinutesPart() + " minutes");
        
        // Minutes between times
        long minutesBetween = ChronoUnit.MINUTES.between(time1, time2);
        System.out.println("Minutes between: " + minutesBetween);
        
        // Checking relationships
        System.out.println("\nDate comparisons:");
        System.out.println("date1 is before date2: " + date1.isBefore(date2));
        System.out.println("date1 is after date2: " + date1.isAfter(date2));
        System.out.println("date1 is equal to date2: " + date1.isEqual(date2));
    }
    
    private static void demonstrateGotchas() {
        System.out.println("\n=== Common Gotchas and Edge Cases ===");
        
        // GOTCHA 1: Immutability
        System.out.println("GOTCHA 1: Immutability");
        LocalDate date = LocalDate.of(2023, 1, 1);
        date.plusDays(1); // This doesn't change date!
        System.out.println("Date after plusDays(1) without assignment: " + date);
        
        date = date.plusDays(1); // Correct way to update
        System.out.println("Date after proper assignment: " + date);
        
        // GOTCHA 2: Month numbering
        System.out.println("\nGOTCHA 2: Month numbering");
        System.out.println("January is month " + Month.JANUARY.getValue() + " (not 0)");
        
        // GOTCHA 3: Date validity
        System.out.println("\nGOTCHA 3: Date validity");
        try {
            LocalDate invalidDate = LocalDate.of(2023, Month.FEBRUARY, 30);
            System.out.println("This won't print");
        } catch (DateTimeException e) {
            System.out.println("Caught exception: " + e.getMessage());
        }
        
        // GOTCHA 4: Time zone awareness
        System.out.println("\nGOTCHA 4: Time zone awareness");
        System.out.println("LocalDate/Time/DateTime are NOT timezone-aware");
        System.out.println("Use ZonedDateTime for timezone information");
        
        // GOTCHA 5: Leap years
        System.out.println("\nGOTCHA 5: Leap years");
        LocalDate feb28_2020 = LocalDate.of(2020, Month.FEBRUARY, 28);
        LocalDate feb29_2020 = feb28_2020.plusDays(1);
        System.out.println("Day after Feb 28, 2020: " + feb29_2020);
        
        LocalDate feb28_2023 = LocalDate.of(2023, Month.FEBRUARY, 28);
        LocalDate mar1_2023 = feb28_2023.plusDays(1);
        System.out.println("Day after Feb 28, 2023: " + mar1_2023);
        
        // GOTCHA 6: Daylight Saving Time
        System.out.println("\nGOTCHA 6: Daylight Saving Time");
        System.out.println("LocalDateTime doesn't handle DST transitions");
        System.out.println("Use ZonedDateTime for proper DST handling");
    }
}