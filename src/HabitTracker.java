import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class HabitTracker {
    private final List<Habit> habits = new ArrayList<>();
    private int nextId = 1;

    public Habit addHabit(String name) {
        Habit habit = new Habit(nextId++, name.trim());
        habits.add(habit);
        return habit;
    }

    public void setHabits(List<Habit> loadedHabits) {
        habits.clear();
        int maxId = 0;
        for (Habit habit : loadedHabits) {
            habits.add(habit);
            if (habit.getId() > maxId) {
                maxId = habit.getId();
            }
        }
        nextId = maxId + 1;
    }

    public List<Habit> getHabits() {
        return new ArrayList<>(habits);
    }

    public Optional<Habit> findById(int id) {
        for (Habit habit : habits) {
            if (habit.getId() == id) {
                return Optional.of(habit);
            }
        }
        return Optional.empty();
    }

    public String markHabitDoneToday(int id) {
        Optional<Habit> found = findById(id);
        if (found.isEmpty()) {
            return "Error: Habit #" + id + " does not exist.";
        }
        return found.get().markDoneToday();
    }

    public String markHabitDoneOnDate(int id, LocalDate date) {
        Optional<Habit> found = findById(id);
        if (found.isEmpty()) {
            return "Error: Habit #" + id + " does not exist.";
        }
        return found.get().markDoneOn(date);
    }
}