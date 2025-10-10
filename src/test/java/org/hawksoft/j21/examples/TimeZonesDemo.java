package org.hawksoft.j21.examples;

import java.time.*;
import java.time.format.DateTimeFormatter;
import java.time.temporal.ChronoUnit;
import java.time.zone.ZoneOffsetTransition;
import java.time.zone.ZoneRules;
import java.util.Set;

/**
 * Demonstrates the use of time zones and daylight saving time in Java.
 */
public class TimeZonesDemo {
    public static void main(String[] args) {
        // Basic time zone concepts
        demonstrateBasicTimeZones();

        // ZonedDateTime examples
        demonstrateZonedDateTime();

        // Converting between time zones
        demonstrateTimeZoneConversion();

        // Daylight Saving Time (DST)
        demonstrateDaylightSavingTime();

        // OffsetDateTime and OffsetTime
        demonstrateOffsetDateTimeAndTime();

        // Common gotchas and edge cases
        demonstrateGotchas();
    }

    private static void demonstrateBasicTimeZones() {
        System.out.println("\n=== Basic Time Zone Concepts ===");

        // Get the system default time zone
        ZoneId defaultZone = ZoneId.systemDefault();
        System.out.println("System default time zone: " + defaultZone);

        // Get a specific time zone by ID
        ZoneId newYork = ZoneId.of("America/New_York");
        System.out.println("New York time zone: " + newYork);

        // Get a time zone by offset
        ZoneId offsetZone = ZoneId.of("+02:00");
        System.out.println("Zone with +02:00 offset: " + offsetZone);

        // List available zone IDs (showing just a few)
        Set<String> availableZoneIds = ZoneId.getAvailableZoneIds();
        System.out.println("\nTotal available zone IDs: " + availableZoneIds.size());
        System.out.println("Sample zone IDs:");
        availableZoneIds.stream()
            .filter(id -> id.startsWith("America") || id.startsWith("Europe") || id.startsWith("Asia"))
            .limit(10)
            .forEach(id -> System.out.println("  " + id));

        // Get zone rules
        ZoneRules newYorkRules = newYork.getRules();
        System.out.println("\nNew York zone rules:");
        System.out.println("Is fixed offset: " + newYorkRules.isFixedOffset());

        // Current offset
        ZoneOffset currentOffset = newYorkRules.getOffset(Instant.now());
        System.out.println("Current offset: " + currentOffset);
    }

    private static void demonstrateZonedDateTime() {
        System.out.println("\n=== ZonedDateTime Examples ===");

        // Current date and time in system default time zone
        ZonedDateTime nowLocal = ZonedDateTime.now();
        System.out.println("Current local date and time: " + nowLocal);

        // Current date and time in a specific time zone
        ZoneId tokyo = ZoneId.of("Asia/Tokyo");
        ZonedDateTime nowTokyo = ZonedDateTime.now(tokyo);
        System.out.println("Current date and time in Tokyo: " + nowTokyo);

        // Creating ZonedDateTime from LocalDateTime
        LocalDateTime localDateTime = LocalDateTime.of(2023, Month.DECEMBER, 31, 23, 59, 59);
        ZonedDateTime zonedDateTime = localDateTime.atZone(ZoneId.of("Europe/Paris"));
        System.out.println("New Year's Eve in Paris: " + zonedDateTime);

        // Creating ZonedDateTime from Instant
        Instant instant = Instant.now();
        ZonedDateTime fromInstant = instant.atZone(ZoneId.of("Australia/Sydney"));
        System.out.println("Current instant in Sydney: " + fromInstant);

        // Formatting ZonedDateTime
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss z VV");
        System.out.println("Formatted: " + zonedDateTime.format(formatter));

        // Getting components
        System.out.println("\nComponents of ZonedDateTime:");
        System.out.println("Date: " + zonedDateTime.toLocalDate());
        System.out.println("Time: " + zonedDateTime.toLocalTime());
        System.out.println("Zone: " + zonedDateTime.getZone());
        System.out.println("Offset: " + zonedDateTime.getOffset());
    }

    private static void demonstrateTimeZoneConversion() {
        System.out.println("\n=== Time Zone Conversion ===");

        // Create a ZonedDateTime in one time zone
        ZonedDateTime newYorkTime = ZonedDateTime.of(
            LocalDateTime.of(2023, Month.JULY, 15, 10, 0),
            ZoneId.of("America/New_York")
        );
        System.out.println("Original time in New York: " + newYorkTime);

        // Convert to different time zones
        ZonedDateTime tokyoTime = newYorkTime.withZoneSameInstant(ZoneId.of("Asia/Tokyo"));
        System.out.println("Same instant in Tokyo: " + tokyoTime);

        ZonedDateTime londonTime = newYorkTime.withZoneSameInstant(ZoneId.of("Europe/London"));
        System.out.println("Same instant in London: " + londonTime);

        // Calculate time differences
        long hoursDiff = ChronoUnit.HOURS.between(newYorkTime, tokyoTime);
        System.out.println("Hours difference between New York and Tokyo: " + hoursDiff);

        // Converting with same local time (not same instant)
        ZonedDateTime sameLocalTimeInTokyo = newYorkTime.withZoneSameLocal(ZoneId.of("Asia/Tokyo"));
        System.out.println("\nSame local time in Tokyo (different instant): " + sameLocalTimeInTokyo);

        // Compare the two conversion methods
        System.out.println("Time difference between the two conversion methods: " + 
                          ChronoUnit.HOURS.between(tokyoTime, sameLocalTimeInTokyo) + " hours");
    }

    private static void demonstrateDaylightSavingTime() {
        System.out.println("\n=== Daylight Saving Time (DST) ===");

        // Choose a time zone with DST
        ZoneId newYork = ZoneId.of("America/New_York");
        ZoneRules rules = newYork.getRules();

        // Check if a zone uses DST
        System.out.println("Does New York use DST? " + !rules.isFixedOffset());

        // Find DST transitions for a year
        int year = 2023;
        LocalDate startOfYear = LocalDate.of(year, 1, 1);
        LocalDate endOfYear = LocalDate.of(year, 12, 31);

        ZoneOffsetTransition springTransition = null;
        ZoneOffsetTransition fallTransition = null;

        // Find the transitions (this is a simplified approach)
        for (LocalDate date = startOfYear; !date.isAfter(endOfYear); date = date.plusDays(1)) {
            ZoneOffset offsetBefore = rules.getOffset(date.atStartOfDay());
            ZoneOffset offsetAfter = rules.getOffset(date.plusDays(1).atStartOfDay());

            if (!offsetBefore.equals(offsetAfter)) {
                ZoneOffsetTransition transition = rules.getTransition(date.atStartOfDay());
                if (offsetBefore.getTotalSeconds() < offsetAfter.getTotalSeconds()) {
                    springTransition = transition;
                } else {
                    fallTransition = transition;
                }
            }
        }

        if (springTransition != null) {
            System.out.println("\nSpring forward (DST starts): " + springTransition.getDateTimeBefore().toLocalDate());
            System.out.println("Offset before: " + springTransition.getOffsetBefore());
            System.out.println("Offset after: " + springTransition.getOffsetAfter());
            System.out.println("Duration of 'gap': " + springTransition.getDuration().toMinutes() + " minutes");
        }

        if (fallTransition != null) {
            System.out.println("\nFall back (DST ends): " + fallTransition.getDateTimeBefore().toLocalDate());
            System.out.println("Offset before: " + fallTransition.getOffsetBefore());
            System.out.println("Offset after: " + fallTransition.getOffsetAfter());
            System.out.println("Duration of 'overlap': " + fallTransition.getDuration().abs().toMinutes() + " minutes");
        }

        // Handling ambiguous times during DST transitions
        if (fallTransition != null) {
            LocalDateTime ambiguousTime = fallTransition.getDateTimeBefore();

            // Create two ZonedDateTimes for the ambiguous time
            ZonedDateTime earlier = ZonedDateTime.ofLocal(ambiguousTime, newYork, fallTransition.getOffsetBefore());
            ZonedDateTime later = ZonedDateTime.ofLocal(ambiguousTime, newYork, fallTransition.getOffsetAfter());

            System.out.println("\nAmbiguous time during fall transition:");
            System.out.println("Earlier interpretation: " + earlier);
            System.out.println("Later interpretation: " + later);
            System.out.println("Difference in UTC time: " + 
                              ChronoUnit.HOURS.between(earlier.toInstant(), later.toInstant()) + " hours");
        }
    }

    private static void demonstrateOffsetDateTimeAndTime() {
        System.out.println("\n=== OffsetDateTime and OffsetTime ===");

        // Current OffsetDateTime
        OffsetDateTime nowOffset = OffsetDateTime.now();
        System.out.println("Current OffsetDateTime: " + nowOffset);

        // Creating OffsetDateTime with specific offset
        OffsetDateTime specificOffset = OffsetDateTime.of(
            LocalDateTime.of(2023, Month.JULY, 15, 10, 0),
            ZoneOffset.ofHours(5)
        );
        System.out.println("OffsetDateTime with +05:00 offset: " + specificOffset);

        // Converting between OffsetDateTime and ZonedDateTime
        ZonedDateTime zonedFromOffset = specificOffset.atZoneSameInstant(ZoneId.of("Europe/Paris"));
        System.out.println("Converted to ZonedDateTime: " + zonedFromOffset);

        OffsetDateTime offsetFromZoned = zonedFromOffset.toOffsetDateTime();
        System.out.println("Converted back to OffsetDateTime: " + offsetFromZoned);

        // OffsetTime examples
        OffsetTime nowTime = OffsetTime.now();
        System.out.println("\nCurrent OffsetTime: " + nowTime);

        OffsetTime specificTime = OffsetTime.of(LocalTime.of(10, 30), ZoneOffset.ofHours(-4));
        System.out.println("OffsetTime with -04:00 offset: " + specificTime);

        // When to use OffsetDateTime vs ZonedDateTime
        System.out.println("\nUse cases:");
        System.out.println("- Use ZonedDateTime for user-facing applications where time zone rules matter");
        System.out.println("- Use OffsetDateTime for storing timestamps and for system-to-system communication");
    }

    private static void demonstrateGotchas() {
        System.out.println("\n=== Common Gotchas and Edge Cases ===");

        // GOTCHA 1: Non-existent times during DST transitions
        System.out.println("GOTCHA 1: Non-existent times during DST transitions");

        ZoneId newYork = ZoneId.of("America/New_York");

        // Try to create a time that doesn't exist due to DST spring forward
        // (This example assumes DST starts at 2 AM on March 12, 2023, when clocks jump to 3 AM)
        try {
            LocalDateTime nonExistentTime = LocalDateTime.of(2023, 3, 12, 2, 30);
            ZonedDateTime dst = ZonedDateTime.of(nonExistentTime, newYork);
            System.out.println("This might adjust to a valid time: " + dst);
        } catch (DateTimeException e) {
            System.out.println("Caught exception: " + e.getMessage());
        }

        // GOTCHA 2: Ambiguous times during DST transitions
        System.out.println("\nGOTCHA 2: Ambiguous times during DST transitions");

        // (This example assumes DST ends at 2 AM on November 5, 2023, when clocks go back to 1 AM)
        LocalDateTime ambiguousTime = LocalDateTime.of(2023, 11, 5, 1, 30);
        ZonedDateTime ambiguousZdt = ZonedDateTime.of(ambiguousTime, newYork);
        System.out.println("Ambiguous time resolved to: " + ambiguousZdt);
        System.out.println("Offset used: " + ambiguousZdt.getOffset());

        // GOTCHA 3: Time zone database updates
        System.out.println("\nGOTCHA 3: Time zone database updates");
        System.out.println("Time zone rules can change - ensure your JVM's tzdata is up to date");

        // GOTCHA 4: Formatting with time zones
        System.out.println("\nGOTCHA 4: Formatting with time zones");
        ZonedDateTime zdt = ZonedDateTime.now();

        DateTimeFormatter zFormatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss z");
        System.out.println("With time zone name (z): " + zdt.format(zFormatter));

        DateTimeFormatter ZFormatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss Z");
        System.out.println("With offset value (Z): " + zdt.format(ZFormatter));

        DateTimeFormatter VFormatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss VV");
        System.out.println("With zone ID (VV): " + zdt.format(VFormatter));

        // GOTCHA 5: Instant vs ZonedDateTime
        System.out.println("\nGOTCHA 5: Instant vs ZonedDateTime");
        Instant now = Instant.now();
        System.out.println("Instant (always in UTC): " + now);
        System.out.println("Converted to system default zone: " + now.atZone(ZoneId.systemDefault()));
    }
}
