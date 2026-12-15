import java.time.LocalDate;
import java.time.format.DateTimeParseException;

public class Task {
    private final int id;
    private String title;
    private String category;
    private Priority priority;
    private boolean completed;
    private LocalDate dueDate; // Week 1 stretch field (nullable)

    public Task(int id, String title, String category, Priority priority, LocalDate dueDate) {
        this(id, title, category, priority, false, dueDate);
    }

    public Task(int id, String title, String category, Priority priority, boolean completed, LocalDate dueDate) {
        this.id = id;
        this.title = title;
        this.category = (category == null || category.trim().isEmpty()) ? "General" : category.trim();
        this.priority = (priority == null) ? Priority.MEDIUM : priority;
        this.completed = completed;
        this.dueDate = dueDate;
    }

    public int getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public String getCategory() {
        return category;
    }

    public Priority getPriority() {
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
            return LocalDate.parse(trimmed);
        } catch (DateTimeParseException ex) {
            throw new IllegalArgumentException("Invalid date format. Use YYYY-MM-DD (e.g., 2026-12-15) or press Enter to skip.");
        }
    }

    // Pipe-delimited format: id|title|category|PRIORITY|completed|dueDate
    public String toFileLine() {
        String safeTitle = title.replace("|", "/").replace("\n", " ").replace("\r", "");
        String safeCategory = category.replace("|", "/").replace("\n", " ").replace("\r", "");
        String dueStr = (dueDate != null) ? dueDate.toString() : "NONE";
        return id + "|" + safeTitle + "|" + safeCategory + "|" + priority.name() + "|" + completed + "|" + dueStr;
    }

    public static Task fromFileLine(String line) {
        String[] parts = line.split("\\|", -1);
        if (parts.length < 6) {
            throw new IllegalArgumentException("Malformed task line: " + line);
        }
        int id = Integer.parseInt(parts[0].trim());
        String title = parts[1].trim();
        String category = parts[2].trim();
        Priority priority = Priority.valueOf(parts[3].trim());
        boolean completed = Boolean.parseBoolean(parts[4].trim());
        LocalDate dueDate = "NONE".equalsIgnoreCase(parts[5].trim()) ? null : LocalDate.parse(parts[5].trim());
        return new Task(id, title, category, priority, completed, dueDate);
    }

    @Override
    public String toString() {
        String statusBadge = completed ? "[DONE]" : "[PENDING]";
        String dueText = (dueDate != null) ? " | Due: " + dueDate : "";
        return String.format("#%d %s [%s] (%s) %s%s", id, statusBadge, priority.name(), category, title, dueText);
    }
}