import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class FileStorage {
    private final String tasksFilePath;
    private final String habitsFilePath;

    public FileStorage(String tasksFilePath, String habitsFilePath) {
        this.tasksFilePath = tasksFilePath;
        this.habitsFilePath = habitsFilePath;
    }

    public List<Task> loadTasks() {
        List<Task> loaded = new ArrayList<>();
        File file = new File(tasksFilePath);
        if (!file.exists()) {
            return loaded;
        }

        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
            String line;
            while ((line = reader.readLine()) != null) {
                if (line.trim().isEmpty()) {
                    continue;
                }
                try {
                    loaded.add(Task.fromFileLine(line));
                } catch (Exception parseEx) {
                    System.out.println("Warning: Skipped corrupted task record -> " + line);
                }
            }
        } catch (IOException ex) {
            System.out.println("Warning: Could not read " + tasksFilePath + " (" + ex.getMessage() + "). Starting with empty tasks.");
        }
        return loaded;
    }

    public void saveTasks(List<Task> tasks) {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(tasksFilePath))) {
            for (Task task : tasks) {
                writer.write(task.toFileLine());
                writer.newLine();
            }
        } catch (IOException ex) {
            System.out.println("Error: Could not save tasks to " + tasksFilePath + " (" + ex.getMessage() + ").");
        }
    }

    public List<Habit> loadHabits() {
        List<Habit> loaded = new ArrayList<>();
        File file = new File(habitsFilePath);
        if (!file.exists()) {
            return loaded;
        }

        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
            String line;
            while ((line = reader.readLine()) != null) {
                if (line.trim().isEmpty()) {
                    continue;
                }
                try {
                    loaded.add(Habit.fromFileLine(line));
                } catch (Exception parseEx) {
                    System.out.println("Warning: Skipped corrupted habit record -> " + line);
                }
            }
        } catch (IOException ex) {
            System.out.println("Warning: Could not read " + habitsFilePath + " (" + ex.getMessage() + "). Starting with empty habits.");
        }
        return loaded;
    }

    public void saveHabits(List<Habit> habits) {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(habitsFilePath))) {
            for (Habit habit : habits) {
                writer.write(habit.toFileLine());
                writer.newLine();
            }
        } catch (IOException ex) {
            System.out.println("Error: Could not save habits to " + habitsFilePath + " (" + ex.getMessage() + ").");
        }
    }
}