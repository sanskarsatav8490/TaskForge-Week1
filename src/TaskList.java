import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Optional;

public class TaskList {
    private final List<Task> tasks = new ArrayList<>();
    private int nextId = 1;

    public Task addTask(String title, String priority, LocalDate dueDate) {
        Task task = new Task(nextId++, title, priority, dueDate);
        tasks.add(task);
        return task;
    }

    public Optional<Task> findById(int id) {
        for (Task task : tasks) {
            if (task.getId() == id) {
                return Optional.of(task);
            }
        }
        return Optional.empty();
    }

    public String completeTask(int id) {
        Optional<Task> found = findById(id);
        if (found.isEmpty()) {
            return "Error: Task #" + id + " does not exist. No changes made.";
        }

        Task task = found.get();
        if (task.isCompleted()) {
            return "Info: Task #" + id + " (\"" + task.getTitle() + "\") is already marked [DONE].";
        }

        task.markCompleted();
        return "Success: Completed Task #" + id + " (\"" + task.getTitle() + "\").";
    }

    public List<Task> listTasks() {
        List<Task> sorted = new ArrayList<>(tasks);
        sorted.sort(
            Comparator.comparing(Task::isCompleted) // false (incomplete) comes before true (completed)
                      .thenComparingInt(t -> priorityRank(t.getPriority()))
                      .thenComparingInt(Task::getId)
        );
        return sorted;
    }

    public List<Task> getDueTodayOrOverdueTasks(LocalDate today) {
        List<Task> matching = new ArrayList<>();
        for (Task task : listTasks()) {
            if (task.isDueTodayOrOverdue(today)) {
                matching.add(task);
            }
        }
        return matching;
    }

    public boolean isEmpty() {
        return tasks.isEmpty();
    }

    private int priorityRank(String priority) {
        if (priority == null) {
            return 2;
        }
        return switch (priority.trim().toUpperCase()) {
            case "HIGH" -> 0;
            case "MEDIUM" -> 1;
            case "LOW" -> 2;
            default -> 3;
        };
    }
}