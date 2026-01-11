/**
 * ============================================================================
 * JAVA DATE AND TIME API - Complete Guide to java.time Package
 * ============================================================================
 * Modern date/time handling with LocalDate, LocalTime, ZonedDateTime, Duration.
 * 
 * @author Hareram Ray
 * @version 1.0
 * @since 2026-01-11
 */
import java.time.*;
import java.time.format.*;
import java.time.temporal.*;
import java.util.*;

public class DateTimeComplete {

    public static void main(String[] args) {
        
        // =====================================================================
        // SECTION 1: LOCAL DATE
        // =====================================================================
        System.out.println("=".repeat(60));
        System.out.println("SECTION 1: LOCAL DATE");
        System.out.println("=".repeat(60));
        
        // Creating LocalDate
        LocalDate today = LocalDate.now();
        LocalDate specificDate = LocalDate.of(2024, 12, 25);
        LocalDate parsedDate = LocalDate.parse("2024-06-15");
        
        System.out.println("Today: " + today);
        System.out.println("Specific: " + specificDate);
        System.out.println("Parsed: " + parsedDate);
        
        // Getting components
        System.out.println("\nDate components:");
        System.out.println("  Year: " + today.getYear());
        System.out.println("  Month: " + today.getMonth() + " (" + today.getMonthValue() + ")");
        System.out.println("  Day of Month: " + today.getDayOfMonth());
        System.out.println("  Day of Week: " + today.getDayOfWeek());
        System.out.println("  Day of Year: " + today.getDayOfYear());
        System.out.println("  Is Leap Year: " + today.isLeapYear());
        
        // Date operations
        System.out.println("\nDate operations:");
        System.out.println("  +1 week: " + today.plusWeeks(1));
        System.out.println("  +2 months: " + today.plusMonths(2));
        System.out.println("  -1 year: " + today.minusYears(1));
        System.out.println("  First day of month: " + today.withDayOfMonth(1));
        
        // Temporal adjusters
        System.out.println("\nTemporal Adjusters:");
        System.out.println("  First day of month: " + 
            today.with(TemporalAdjusters.firstDayOfMonth()));
        System.out.println("  Last day of month: " + 
            today.with(TemporalAdjusters.lastDayOfMonth()));
        System.out.println("  Next Friday: " + 
            today.with(TemporalAdjusters.next(DayOfWeek.FRIDAY)));
        System.out.println("  First Monday of month: " + 
            today.with(TemporalAdjusters.firstInMonth(DayOfWeek.MONDAY)));
        
        // =====================================================================
        // SECTION 2: LOCAL TIME
        // =====================================================================
        System.out.println("\n" + "=".repeat(60));
        System.out.println("SECTION 2: LOCAL TIME");
        System.out.println("=".repeat(60));
        
        LocalTime now = LocalTime.now();
        LocalTime specificTime = LocalTime.of(14, 30, 45);
        LocalTime parsedTime = LocalTime.parse("09:15:30");
        
        System.out.println("Now: " + now);
        System.out.println("Specific: " + specificTime);
        System.out.println("Parsed: " + parsedTime);
        
        System.out.println("\nTime components:");
        System.out.println("  Hour: " + now.getHour());
        System.out.println("  Minute: " + now.getMinute());
        System.out.println("  Second: " + now.getSecond());
        System.out.println("  Nano: " + now.getNano());
        
        System.out.println("\nTime operations:");
        System.out.println("  +2 hours: " + now.plusHours(2));
        System.out.println("  -30 mins: " + now.minusMinutes(30));
        System.out.println("  Truncated to hours: " + now.truncatedTo(ChronoUnit.HOURS));
        
        // =====================================================================
        // SECTION 3: LOCAL DATE TIME
        // =====================================================================
        System.out.println("\n" + "=".repeat(60));
        System.out.println("SECTION 3: LOCAL DATE TIME");
        System.out.println("=".repeat(60));
        
        LocalDateTime nowDateTime = LocalDateTime.now();
        LocalDateTime combined = LocalDateTime.of(today, specificTime);
        LocalDateTime specific = LocalDateTime.of(2024, 12, 25, 10, 30, 0);
        
        System.out.println("Now: " + nowDateTime);
        System.out.println("Combined: " + combined);
        System.out.println("Specific: " + specific);
        
        // Conversions
        LocalDate dateFromDateTime = nowDateTime.toLocalDate();
        LocalTime timeFromDateTime = nowDateTime.toLocalTime();
        System.out.println("\nExtracted date: " + dateFromDateTime);
        System.out.println("Extracted time: " + timeFromDateTime);
        
        // =====================================================================
        // SECTION 4: ZONED DATE TIME
        // =====================================================================
        System.out.println("\n" + "=".repeat(60));
        System.out.println("SECTION 4: ZONED DATE TIME");
        System.out.println("=".repeat(60));
        
        ZonedDateTime zonedNow = ZonedDateTime.now();
        ZonedDateTime zonedUTC = ZonedDateTime.now(ZoneId.of("UTC"));
        ZonedDateTime zonedNY = ZonedDateTime.now(ZoneId.of("America/New_York"));
        ZonedDateTime zonedTokyo = ZonedDateTime.now(ZoneId.of("Asia/Tokyo"));
        
        System.out.println("Local zone: " + zonedNow);
        System.out.println("UTC: " + zonedUTC);
        System.out.println("New York: " + zonedNY);
        System.out.println("Tokyo: " + zonedTokyo);
        
        // Convert between zones
        ZonedDateTime converted = zonedNow.withZoneSameInstant(ZoneId.of("Europe/London"));
        System.out.println("\nConverted to London: " + converted);
        
        // Get all zone IDs
        System.out.println("\nSample zones:");
        ZoneId.getAvailableZoneIds().stream()
            .filter(z -> z.startsWith("Asia/"))
            .limit(5)
            .forEach(z -> System.out.println("  " + z));
        
        // =====================================================================
        // SECTION 5: INSTANT AND EPOCH
        // =====================================================================
        System.out.println("\n" + "=".repeat(60));
        System.out.println("SECTION 5: INSTANT AND EPOCH");
        System.out.println("=".repeat(60));
        
        Instant instantNow = Instant.now();
        Instant epoch = Instant.EPOCH;
        Instant fromEpoch = Instant.ofEpochSecond(1609459200);  // 2021-01-01 00:00:00 UTC
        
        System.out.println("Now: " + instantNow);
        System.out.println("Epoch: " + epoch);
        System.out.println("From epoch: " + fromEpoch);
        System.out.println("Epoch millis: " + instantNow.toEpochMilli());
        
        // Convert between Instant and ZonedDateTime
        ZonedDateTime fromInstant = instantNow.atZone(ZoneId.systemDefault());
        Instant backToInstant = zonedNow.toInstant();
        System.out.println("\nInstant -> ZonedDateTime: " + fromInstant);
        
        // =====================================================================
        // SECTION 6: PERIOD AND DURATION
        // =====================================================================
        System.out.println("\n" + "=".repeat(60));
        System.out.println("SECTION 6: PERIOD AND DURATION");
        System.out.println("=".repeat(60));
        
        // Period (date-based: years, months, days)
        Period period = Period.between(
            LocalDate.of(2020, 1, 1),
            LocalDate.of(2024, 6, 15)
        );
        System.out.println("Period: " + period);
        System.out.println("  Years: " + period.getYears());
        System.out.println("  Months: " + period.getMonths());
        System.out.println("  Days: " + period.getDays());
        
        Period customPeriod = Period.of(1, 2, 3);  // 1 year, 2 months, 3 days
        System.out.println("Custom period: " + customPeriod);
        
        // Duration (time-based: hours, minutes, seconds)
        Duration duration = Duration.between(
            LocalTime.of(9, 0),
            LocalTime.of(17, 30)
        );
        System.out.println("\nDuration: " + duration);
        System.out.println("  Hours: " + duration.toHours());
        System.out.println("  Minutes: " + duration.toMinutes());
        System.out.println("  Seconds: " + duration.getSeconds());
        
        Duration customDuration = Duration.ofHours(2).plusMinutes(30);
        System.out.println("Custom duration: " + customDuration);
        
        // =====================================================================
        // SECTION 7: FORMATTING AND PARSING
        // =====================================================================
        System.out.println("\n" + "=".repeat(60));
        System.out.println("SECTION 7: FORMATTING AND PARSING");
        System.out.println("=".repeat(60));
        
        LocalDateTime dateTime = LocalDateTime.now();
        
        // Predefined formatters
        System.out.println("ISO_LOCAL_DATE: " + 
            dateTime.format(DateTimeFormatter.ISO_LOCAL_DATE));
        System.out.println("ISO_LOCAL_DATE_TIME: " + 
            dateTime.format(DateTimeFormatter.ISO_LOCAL_DATE_TIME));
        
        // Custom patterns
        DateTimeFormatter custom1 = DateTimeFormatter.ofPattern("dd/MM/yyyy");
        DateTimeFormatter custom2 = DateTimeFormatter.ofPattern("MMMM d, yyyy");
        DateTimeFormatter custom3 = DateTimeFormatter.ofPattern("EEE, MMM d 'at' h:mm a");
        DateTimeFormatter custom4 = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
        
        System.out.println("\nCustom formats:");
        System.out.println("  dd/MM/yyyy: " + dateTime.format(custom1));
        System.out.println("  MMMM d, yyyy: " + dateTime.format(custom2));
        System.out.println("  Full: " + dateTime.format(custom3));
        System.out.println("  Standard: " + dateTime.format(custom4));
        
        // With locale
        DateTimeFormatter germanFormatter = DateTimeFormatter
            .ofPattern("EEEE, d. MMMM yyyy")
            .withLocale(Locale.GERMAN);
        System.out.println("  German: " + dateTime.format(germanFormatter));
        
        // Parsing
        String dateString = "25/12/2024";
        LocalDate parsedWithFormat = LocalDate.parse(dateString, custom1);
        System.out.println("\nParsed '" + dateString + "': " + parsedWithFormat);
        
        // =====================================================================
        // SECTION 8: PRACTICAL EXAMPLES
        // =====================================================================
        System.out.println("\n" + "=".repeat(60));
        System.out.println("SECTION 8: PRACTICAL EXAMPLES");
        System.out.println("=".repeat(60));
        
        // Age calculation
        LocalDate birthDate = LocalDate.of(1990, 5, 15);
        int age = Period.between(birthDate, LocalDate.now()).getYears();
        System.out.println("Age: " + age + " years");
        
        // Days until event
        LocalDate christmas = LocalDate.of(
            LocalDate.now().getYear(), 12, 25);
        if (christmas.isBefore(LocalDate.now())) {
            christmas = christmas.plusYears(1);
        }
        long daysUntilChristmas = ChronoUnit.DAYS.between(LocalDate.now(), christmas);
        System.out.println("Days until Christmas: " + daysUntilChristmas);
        
        // Working days calculation
        LocalDate start = LocalDate.now();
        LocalDate end = start.plusMonths(1);
        long workingDays = start.datesUntil(end)
            .filter(d -> d.getDayOfWeek() != DayOfWeek.SATURDAY)
            .filter(d -> d.getDayOfWeek() != DayOfWeek.SUNDAY)
            .count();
        System.out.println("Working days in next month: " + workingDays);
        
        // Meeting scheduler (next Monday at 10 AM)
        LocalDateTime nextMeeting = LocalDateTime.now()
            .with(TemporalAdjusters.next(DayOfWeek.MONDAY))
            .withHour(10)
            .withMinute(0)
            .withSecond(0);
        System.out.println("Next Monday meeting: " + 
            nextMeeting.format(DateTimeFormatter.ofPattern("EEEE, MMM d 'at' h:mm a")));
        
        // Time zone conversion for meeting
        ZonedDateTime meetingNY = ZonedDateTime.of(
            LocalDateTime.of(2024, 6, 15, 9, 0),
            ZoneId.of("America/New_York")
        );
        ZonedDateTime meetingLondon = meetingNY.withZoneSameInstant(ZoneId.of("Europe/London"));
        ZonedDateTime meetingTokyo = meetingNY.withZoneSameInstant(ZoneId.of("Asia/Tokyo"));
        
        System.out.println("\nGlobal meeting times:");
        System.out.println("  New York: " + meetingNY.format(
            DateTimeFormatter.ofPattern("h:mm a z")));
        System.out.println("  London: " + meetingLondon.format(
            DateTimeFormatter.ofPattern("h:mm a z")));
        System.out.println("  Tokyo: " + meetingTokyo.format(
            DateTimeFormatter.ofPattern("h:mm a z")));
        
        System.out.println("\n" + "=".repeat(60));
        System.out.println("PROGRAM COMPLETE");
        System.out.println("=".repeat(60));
    }
}
