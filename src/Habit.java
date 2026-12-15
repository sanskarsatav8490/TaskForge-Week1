import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

public class Habit {
    private final int id;
    private String name;
    private int currentStreak;
    private int longestStreak; // Week 2 stretch goal
    private LocalDate lastCompletedDate;

    public Habit(int id, String name) {
        this(id, name, 0, 0, null);
    }

    public Habit(int id, String name, int currentStreak, int longestStreak, LocalDate lastCompletedDate) {
        this.id = id;
        this.name = name;
        this.currentStreak = Math.max(0, currentStreak);
        this.longestStreak = Math.max(this.currentStreak, longestStreak);
        this.lastCompletedDate = lastCompletedDate;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public int getCurrentStreak() {
        return currentStreak;
    }

    public int getLongestStreak() {
        return longestStreak;
    }

    public LocalDate getLastCompletedDate() {
        return lastCompletedDate;
    }

    public String markDoneToday() {
        return markDoneOn(LocalDate.now());
    }

    public String markDoneOn(LocalDate date) {
        if (lastCompletedDate != null && lastCompletedDate.isEqual(date)) {
            return "Info: Habit \"" + name + "\" is already marked done for " + date + " (Streak: " + currentStreak + " days).";
        }

        String statusNote;
        if (lastCompletedDate == null) {
            currentStreak = 1;
            statusNote = "Started streak!";
        } else {
            long daysBetween = ChronoUnit.DAYS.between(lastCompletedDate, date);
            if (daysBetween == 1) {
                currentStreak++;
                statusNote = "Consecutive day! Streak increased.";
            } else if (daysBetween > 1) {
                currentStreak = 1;
                statusNote = "Missed " + (daysBetween - 1) + " day(s) — current streak reset to 1 (Best kept at " + longestStreak + ").";
            } else {
                return "Info: Date " + date + " is earlier than last completed date (" + lastCompletedDate + "). No change.";
            }
        }

        lastCompletedDate = date;
        if (currentStreak > longestStreak) {
            longestStreak = currentStreak;
        }
        return "Success: \"" + name + "\" marked done for " + date + ". " + statusNote
                + " Current Streak: " + currentStreak + " | Best Streak: " + longestStreak;
    }

    // Format: id|name|currentStreak|longestStreak|lastCompletedDate
    public String toFileLine() {
        String safeName = name.replace("|", "/").replace("\n", " ").replace("\r", "");
        String dateStr = (lastCompletedDate != null) ? lastCompletedDate.toString() : "NONE";
        return id + "|" + safeName + "|" + currentStreak + "|" + longestStreak + "|" + dateStr;
    }

    public static Habit fromFileLine(String line) {
        String[] parts = line.split("\\|", -1);
        if (parts.length < 5) {
            throw new IllegalArgumentException("Malformed habit line: " + line);
        }
        int id = Integer.parseInt(parts[0].trim());
        String name = parts[1].trim();
        int currentStreak = Integer.parseInt(parts[2].trim());
        int longestStreak = Integer.parseInt(parts[3].trim());
        LocalDate lastDate = "NONE".equalsIgnoreCase(parts[4].trim()) ? null : LocalDate.parse(parts[4].trim());
        return new Habit(id, name, currentStreak, longestStreak, lastDate);
    }

    @Override
    public String toString() {
        String lastStr = (lastCompletedDate != null) ? lastCompletedDate.toString() : "Never";
        return String.format("#%d %s | Current Streak: %d day(s) | Best Streak: %d day(s) | Last Done: %s",
                id, name, currentStreak, longestStreak, lastStr);
    }
}