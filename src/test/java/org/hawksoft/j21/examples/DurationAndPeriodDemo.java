package org.hawksoft.j21.examples;

import java.time.*;
import java.time.temporal.ChronoUnit;
import java.time.temporal.TemporalAdjusters;
import java.time.temporal.UnsupportedTemporalTypeException;

/**
 * Demonstrates the use of Duration and Period classes in Java's Date-Time API.
 */
public class DurationAndPeriodDemo {
    public static void main(String[] args) {
        // Duration basics
        demonstrateDurationBasics();

        // Period basics
        demonstratePeriodBasics();

        // Instant basics
        demonstrateInstantBasics();

        // Practical examples
        demonstratePracticalExamples();

        // Common gotchas and edge cases
        demonstrateGotchas();
    }

    private static void demonstrateDurationBasics() {
        System.out.println("\n=== Duration Basics ===");

        // Creating durations
        Duration twoHours = Duration.ofHours(2);
        System.out.println("Two hours: " + twoHours);

        Duration tenMinutes = Duration.ofMinutes(10);
        System.out.println("Ten minutes: " + tenMinutes);

        Duration thirtySeconds = Duration.ofSeconds(30);
        System.out.println("Thirty seconds: " + thirtySeconds);

        Duration millis = Duration.ofMillis(500);
        System.out.println("500 milliseconds: " + millis);

        Duration nanos = Duration.ofNanos(1_000_000);
        System.out.println("1 million nanoseconds: " + nanos);

        // Creating duration from temporal amount
        Duration threeHours = Duration.of(3, ChronoUnit.HOURS);
        System.out.println("Three hours: " + threeHours);

        // Creating duration between two time-based objects
        LocalTime start = LocalTime.of(9, 0);
        LocalTime end = LocalTime.of(17, 30);
        Duration workday = Duration.between(start, end);
        System.out.println("Workday duration: " + workday);

        // Getting components of duration
        System.out.println("\nComponents of workday duration:");
        System.out.println("Seconds: " + workday.getSeconds());
        System.out.println("Nano adjustment: " + workday.getNano());

        // Converting to different units
        System.out.println("\nWorkday duration in different units:");
        System.out.println("Hours: " + workday.toHours());
        System.out.println("Minutes: " + workday.toMinutes());
        System.out.println("Seconds: " + workday.toSeconds());
        System.out.println("Millis: " + workday.toMillis());
        System.out.println("Nanos: " + workday.toNanos());

        // Java 9+ methods for getting parts
        System.out.println("\nWorkday duration parts (Java 9+):");
        System.out.println("Hours part: " + workday.toHoursPart());
        System.out.println("Minutes part: " + workday.toMinutesPart());
        System.out.println("Seconds part: " + workday.toSecondsPart());
        System.out.println("Millis part: " + workday.toMillisPart());
        System.out.println("Nanos part: " + workday.toNanosPart());

        // Duration arithmetic
        System.out.println("\nDuration arithmetic:");
        Duration plusOneHour = workday.plusHours(1);
        System.out.println("Workday + 1 hour: " + plusOneHour);

        Duration minusThirtyMinutes = workday.minusMinutes(30);
        System.out.println("Workday - 30 minutes: " + minusThirtyMinutes);

        Duration multiplied = workday.multipliedBy(2);
        System.out.println("Workday × 2: " + multiplied);

        Duration divided = workday.dividedBy(2);
        System.out.println("Workday ÷ 2: " + divided);

        // Negating a duration
        Duration negated = workday.negated();
        System.out.println("Negated workday: " + negated);

        // Absolute value
        System.out.println("Absolute value of negated: " + negated.abs());
    }

    private static void demonstratePeriodBasics() {
        System.out.println("\n=== Period Basics ===");

        // Creating periods
        Period oneYear = Period.ofYears(1);
        System.out.println("One year: " + oneYear);

        Period sixMonths = Period.ofMonths(6);
        System.out.println("Six months: " + sixMonths);

        Period twoWeeks = Period.ofWeeks(2);
        System.out.println("Two weeks: " + twoWeeks);

        Period threeDays = Period.ofDays(3);
        System.out.println("Three days: " + threeDays);

        // Creating composite periods
        Period yearAndSixMonths = Period.of(1, 6, 0);
        System.out.println("1 year and 6 months: " + yearAndSixMonths);

        // Creating period between two dates
        LocalDate startDate = LocalDate.of(2023, 1, 1);
        LocalDate endDate = LocalDate.of(2023, 12, 31);
        Period datePeriod = Period.between(startDate, endDate);
        System.out.println("Period between " + startDate + " and " + endDate + ": " + datePeriod);

        // Getting components of period
        System.out.println("\nComponents of date period:");
        System.out.println("Years: " + datePeriod.getYears());
        System.out.println("Months: " + datePeriod.getMonths());
        System.out.println("Days: " + datePeriod.getDays());

        // Period arithmetic
        System.out.println("\nPeriod arithmetic:");
        Period plusTwoMonths = datePeriod.plusMonths(2);
        System.out.println("Date period + 2 months: " + plusTwoMonths);

        Period minusOneYear = datePeriod.minusYears(1);
        System.out.println("Date period - 1 year: " + minusOneYear);

        Period multiplied = datePeriod.multipliedBy(2);
        System.out.println("Date period × 2: " + multiplied);

        // Normalized periods
        Period unnormalized = Period.of(1, 15, 0);
        System.out.println("\nUnnormalized period: " + unnormalized);

        Period normalized = unnormalized.normalized();
        System.out.println("Normalized period: " + normalized);

        // Note: normalized() only normalizes years and months, not days
        Period withExcessDays = Period.of(0, 0, 40);
        System.out.println("Period with 40 days: " + withExcessDays);
        System.out.println("After normalization: " + withExcessDays.normalized());
    }

    private static void demonstrateInstantBasics() {
        System.out.println("\n=== Instant Basics ===");

        // Current instant
        Instant now = Instant.now();
        System.out.println("Current instant: " + now);

        // Creating instants
        Instant epoch = Instant.EPOCH;
        System.out.println("Epoch instant (1970-01-01T00:00:00Z): " + epoch);

        Instant fromEpochSecond = Instant.ofEpochSecond(1500000000);
        System.out.println("Instant from epoch second: " + fromEpochSecond);

        Instant fromEpochMilli = Instant.ofEpochMilli(1500000000000L);
        System.out.println("Instant from epoch milli: " + fromEpochMilli);

        // Getting components
        System.out.println("\nComponents of current instant:");
        System.out.println("Epoch second: " + now.getEpochSecond());
        System.out.println("Nano adjustment: " + now.getNano());

        // Instant arithmetic
        System.out.println("\nInstant arithmetic:");
        Instant oneHourLater = now.plusSeconds(3600);
        System.out.println("One hour later: " + oneHourLater);

        Instant oneDayEarlier = now.minus(1, ChronoUnit.DAYS);
        System.out.println("One day earlier: " + oneDayEarlier);

        // Duration between instants
        Duration duration = Duration.between(oneDayEarlier, oneHourLater);
        System.out.println("Duration between: " + duration);

        // Converting to/from other date-time objects
        ZonedDateTime zdt = now.atZone(ZoneId.systemDefault());
        System.out.println("\nAs ZonedDateTime in system default zone: " + zdt);

        Instant backToInstant = zdt.toInstant();
        System.out.println("Back to Instant: " + backToInstant);
    }

    private static void demonstratePracticalExamples() {
        System.out.println("\n=== Practical Examples ===");

        // Example 1: Calculate age
        LocalDate birthDate = LocalDate.of(1990, 5, 15);
        LocalDate currentDate = LocalDate.now();
        Period age = Period.between(birthDate, currentDate);

        System.out.println("Age: " + age.getYears() + " years, " + 
                          age.getMonths() + " months, " + 
                          age.getDays() + " days");

        // Example 2: Add business days (skipping weekends)
        LocalDate startDate = LocalDate.of(2023, 7, 10); // Assuming this is a Monday
        System.out.println("Start date: " + startDate + " (" + startDate.getDayOfWeek() + ")");

        LocalDate endDate = addBusinessDays(startDate, 10);
        System.out.println("After adding 10 business days: " + endDate + " (" + endDate.getDayOfWeek() + ")");

        // Example 3: Calculate time until next event
        LocalDateTime now = LocalDateTime.now();
        LocalDateTime nextMeeting = now.with(TemporalAdjusters.next(DayOfWeek.MONDAY))
                                      .withHour(9).withMinute(0).withSecond(0);

        Duration timeUntilMeeting = Duration.between(now, nextMeeting);
        long days = timeUntilMeeting.toDays();
        long hours = timeUntilMeeting.minusDays(days).toHours();
        long minutes = timeUntilMeeting.minusDays(days).minusHours(hours).toMinutes();

        System.out.println("\nTime until next Monday's meeting: " + 
                          days + " days, " + 
                          hours + " hours, " + 
                          minutes + " minutes");

        // Example 4: Flight duration calculation
        LocalDateTime departure = LocalDateTime.of(2023, 7, 15, 10, 0);
        LocalDateTime arrival = LocalDateTime.of(2023, 7, 15, 14, 30);

        Duration flightDuration = Duration.between(departure, arrival);
        System.out.println("\nFlight duration: " + 
                          flightDuration.toHours() + " hours, " + 
                          flightDuration.toMinutesPart() + " minutes");
    }

    private static LocalDate addBusinessDays(LocalDate date, int days) {
        LocalDate result = date;
        int addedDays = 0;

        while (addedDays < days) {
            result = result.plusDays(1);
            if (!(result.getDayOfWeek() == DayOfWeek.SATURDAY || 
                  result.getDayOfWeek() == DayOfWeek.SUNDAY)) {
                addedDays++;
            }
        }

        return result;
    }

    private static void demonstrateGotchas() {
        System.out.println("\n=== Common Gotchas and Edge Cases ===");

        // GOTCHA 1: Period vs Duration for different units
        System.out.println("GOTCHA 1: Period vs Duration for different units");
        System.out.println("Use Period for date-based amounts (years, months, days)");
        System.out.println("Use Duration for time-based amounts (hours, minutes, seconds)");

        // GOTCHA 2: Period doesn't represent a fixed amount of time
        System.out.println("\nGOTCHA 2: Period doesn't represent a fixed amount of time");

        Period oneMonth = Period.ofMonths(1);
        LocalDate jan31 = LocalDate.of(2023, 1, 31);
        LocalDate feb28 = jan31.plus(oneMonth);

        System.out.println("January 31 + 1 month = " + feb28);

        LocalDate mar31 = LocalDate.of(2023, 3, 31);
        LocalDate apr30 = mar31.plus(oneMonth);

        System.out.println("March 31 + 1 month = " + apr30);

        // GOTCHA 3: Duration and different time zones
        System.out.println("\nGOTCHA 3: Duration and different time zones");

        ZonedDateTime zdt1 = ZonedDateTime.of(
            LocalDateTime.of(2023, 3, 12, 1, 30),
            ZoneId.of("America/New_York")
        );

        ZonedDateTime zdt2 = zdt1.plusHours(1);

        System.out.println("Start: " + zdt1);
        System.out.println("Plus 1 hour: " + zdt2);

        Duration between = Duration.between(zdt1, zdt2);
        System.out.println("Duration between: " + between);

        // GOTCHA 4: Immutability
        System.out.println("\nGOTCHA 4: Immutability");

        Duration duration = Duration.ofHours(2);
        duration.plusMinutes(30); // This doesn't change duration!

        System.out.println("After plusMinutes without assignment: " + duration);

        duration = duration.plusMinutes(30); // Correct way
        System.out.println("After proper assignment: " + duration);

        // GOTCHA 5: Instant is always in UTC
        System.out.println("\nGOTCHA 5: Instant is always in UTC");

        Instant instant = Instant.now();
        System.out.println("Current instant: " + instant);

        // This would cause an exception:
        try {
            instant.plus(Period.ofMonths(1));
        } catch (UnsupportedTemporalTypeException e) {
            System.out.println("Cannot add months to an Instant: " + e.getMessage());
        }

        // This works:
        Instant later = instant.plus(Duration.ofDays(30));
        System.out.println("30 days later: " + later);
    }
}
