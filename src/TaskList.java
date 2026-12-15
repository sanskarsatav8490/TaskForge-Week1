import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Optional;

public class TaskList {
    private final List<Task> tasks = new ArrayList<>();
    private int nextId = 1;

    public Task addTask(String title, String category, Priority priority, LocalDate dueDate) {
        Task task = new Task(nextId++, title, category, priority, dueDate);
        tasks.add(task);
        return task;
    }

    public void setTasks(List<Task> loadedTasks) {
        tasks.clear();
        int maxId = 0;
        for (Task task : loadedTasks) {
            tasks.add(task);
            if (task.getId() > maxId) {
                maxId = task.getId();
            }
        }
        nextId = maxId + 1;
    }

    public List<Task> getAllRawTasks() {
        return new ArrayList<>(tasks);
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
            Comparator.comparing(Task::isCompleted)
                      .thenComparingInt(t -> t.getPriority().getRank())
                      .thenComparingInt(Task::getId)
        );
        return sorted;
    }

    public List<Task> filterByCategory(String category) {
        List<Task> matching = new ArrayList<>();
        for (Task task : listTasks()) {
            if (task.getCategory().equalsIgnoreCase(category.trim())) {
                matching.add(task);
            }
        }
        return matching;
    }

    public List<Task> filterByPriority(Priority priority) {
        List<Task> matching = new ArrayList<>();
        for (Task task : listTasks()) {
            if (task.getPriority() == priority) {
                matching.add(task);
            }
        }
        return matching;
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
}