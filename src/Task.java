import java.time.LocalDate;
import java.time.format.DateTimeParseException;

public class Task {
    private final int id;
    private String title;
    private String priority;
    private boolean completed;
    private LocalDate dueDate; // Optional stretch-goal field (nullable)

    public Task(int id, String title, String priority, LocalDate dueDate) {
        this.id = id;
        this.title = title;
        this.priority = priority;
        this.completed = false;
        this.dueDate = dueDate;
    }

    public int getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public String getPriority() {
        return priority;
    }

    public boolean isCompleted() {
        return completed;
    }

    public LocalDate getDueDate() {
        return dueDate;
    }

    public void markCompleted() {
        this.completed = true;
    }

    public boolean isDueTodayOrOverdue(LocalDate referenceDate) {
        if (completed || dueDate == null) {
            return false;
        }
        return !dueDate.isAfter(referenceDate);
    }

    public static LocalDate parseOptionalDueDate(String rawInput) {
        if (rawInput == null) {
            return null;
        }
        String trimmed = rawInput.trim();
        if (trimmed.isEmpty() || trimmed.equalsIgnoreCase("none") || trimmed.equals("-")) {
            return null;
        }
        try {
            return LocalDate.parse(trimmed); // Expected format: YYYY-MM-DD
        } catch (DateTimeParseException ex) {
            throw new IllegalArgumentException("Invalid date format. Use YYYY-MM-DD (e.g., 2026-12-10) or leave blank.");
        }
    }

    @Override
    public String toString() {
        String statusBadge = completed ? "[DONE] ✓" : "[PENDING]";
        String dueText = (dueDate != null) ? " | Due: " + dueDate : "";
        return String.format("#%d %s [%s] %s%s", id, statusBadge, priority, title, dueText);
    }
}