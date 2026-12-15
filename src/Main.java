import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.List;
import java.util.Scanner;

public class Main {
    private static final String TASKS_FILE = "tasks.txt";
    private static final String HABITS_FILE = "habits.txt";

    public static void main(String[] args) {
        FileStorage storage = new FileStorage(TASKS_FILE, HABITS_FILE);
        TaskList taskList = new TaskList();
        HabitTracker habitTracker = new HabitTracker();

        // Load saved state on startup
        taskList.setTasks(storage.loadTasks());
        habitTracker.setHabits(storage.loadHabits());

        Scanner scanner = new Scanner(System.in);
        boolean running = true;

        System.out.println("=== TaskForge - Personal Task & Habit Tracker (Week 2) ===");
        System.out.println("Loaded " + taskList.getAllRawTasks().size() + " task(s) and "
                + habitTracker.getHabits().size() + " habit(s) from storage.\n");

        while (running) {
            printMenu();
            System.out.print("Choose an option: ");
            String choice = scanner.nextLine().trim();

            switch (choice) {
                case "1" -> handleAddTask(scanner, taskList);
                case "2" -> handleListTasks(taskList);
                case "3" -> handleCompleteTask(scanner, taskList);
                case "4" -> handleFilterTasks(scanner, taskList);
                case "5" -> handleDueTodayOrOverdue(taskList);
                case "6" -> handleAddHabit(scanner, habitTracker);
                case "7" -> handleListHabits(habitTracker);
                case "8" -> handleMarkHabitDoneToday(scanner, habitTracker);
                case "9" -> handleSimulateHabitDate(scanner, habitTracker);
                case "0" -> {
                    storage.saveTasks(taskList.getAllRawTasks());
                    storage.saveHabits(habitTracker.getHabits());
                    running = false;
                    System.out.println("Saved tasks to " + TASKS_FILE + " and habits to " + HABITS_FILE + ". Goodbye!");
                }
                default -> System.out.println("Invalid option. Please enter a number from 0 to 9.");
            }
            System.out.println();
        }

        scanner.close();
    }

    private static void printMenu() {
        System.out.println("--- Tasks ---");
        System.out.println("1) Add task");
        System.out.println("2) List all tasks");
        System.out.println("3) Complete task");
        System.out.println("4) Filter tasks (by category or priority)");
        System.out.println("5) List tasks due today or overdue");
        System.out.println("--- Habits ---");
        System.out.println("6) Add habit");
        System.out.println("7) List habits & streaks");
        System.out.println("8) Mark habit done today");
        System.out.println("9) Log habit on specific date (YYYY-MM-DD)");
        System.out.println("0) Save & Exit");
    }

    private static void handleAddTask(Scanner scanner, TaskList taskList) {
        System.out.print("Enter task title: ");
        String title = scanner.nextLine().trim();
        if (title.isEmpty()) {
            System.out.println("Error: Task title cannot be empty.");
            return;
        }

        System.out.print("Enter category (e.g., Work, Study, Personal) [default: General]: ");
        String category = scanner.nextLine().trim();
        if (category.isEmpty()) {
            category = "General";
        }

        Priority priority = readPriority(scanner);

        LocalDate dueDate = null;
        while (true) {
            System.out.print("Enter due date (YYYY-MM-DD) or press Enter to skip: ");
            String rawDate = scanner.nextLine();
            try {
                dueDate = Task.parseOptionalDueDate(rawDate);
                break;
            } catch (IllegalArgumentException ex) {
                System.out.println(ex.getMessage());
            }
        }

        Task created = taskList.addTask(title, category, priority, dueDate);
        System.out.println("Added: " + created);
    }

    private static Priority readPriority(Scanner scanner) {
        while (true) {
            System.out.print("Enter priority (HIGH, MEDIUM, LOW): ");
            try {
                return Priority.fromInput(scanner.nextLine());
            } catch (IllegalArgumentException ex) {
                System.out.println(ex.getMessage());
            }
        }
    }

    private static void handleListTasks(TaskList taskList) {
        List<Task> tasks = taskList.listTasks();
        if (tasks.isEmpty()) {
            System.out.println("No tasks found.");
            return;
        }

        System.out.println("--- Tasks (Incomplete First) ---");
        for (Task task : tasks) {
            System.out.println(task);
        }
    }

    private static void handleCompleteTask(Scanner scanner, TaskList taskList) {
        System.out.print("Enter task ID to complete: ");
        String rawId = scanner.nextLine().trim();
        try {
            int id = Integer.parseInt(rawId);
            System.out.println(taskList.completeTask(id));
        } catch (NumberFormatException ex) {
            System.out.println("Error: Please enter a valid numeric task ID.");
        }
    }

    private static void handleFilterTasks(Scanner scanner, TaskList taskList) {
        System.out.print("Filter by (1) Category or (2) Priority? ");
        String mode = scanner.nextLine().trim();
        if ("1".equals(mode)) {
            System.out.print("Enter category name: ");
            String category = scanner.nextLine().trim();
            List<Task> filtered = taskList.filterByCategory(category);
            if (filtered.isEmpty()) {
                System.out.println("No tasks found in category \"" + category + "\".");
                return;
            }
            System.out.println("--- Tasks in Category: " + category + " ---");
            for (Task task : filtered) {
                System.out.println(task);
            }
        } else if ("2".equals(mode)) {
            Priority priority = readPriority(scanner);
            List<Task> filtered = taskList.filterByPriority(priority);
            if (filtered.isEmpty()) {
                System.out.println("No tasks found with priority " + priority + ".");
                return;
            }
            System.out.println("--- Tasks with Priority: " + priority + " ---");
            for (Task task : filtered) {
                System.out.println(task);
            }
        } else {
            System.out.println("Invalid filter choice. Enter 1 or 2.");
        }
    }

    private static void handleDueTodayOrOverdue(TaskList taskList) {
        LocalDate today = LocalDate.now();
        List<Task> dueTasks = taskList.getDueTodayOrOverdueTasks(today);
        if (dueTasks.isEmpty()) {
            System.out.println("No incomplete tasks due today (" + today + ") or overdue.");
            return;
        }

        System.out.println("--- Tasks Due Today (" + today + ") or Overdue ---");
        for (Task task : dueTasks) {
            System.out.println(task);
        }
    }

    private static void handleAddHabit(Scanner scanner, HabitTracker habitTracker) {
        System.out.print("Enter habit name (e.g., Solve 1 LeetCode problem): ");
        String name = scanner.nextLine().trim();
        if (name.isEmpty()) {
            System.out.println("Error: Habit name cannot be empty.");
            return;
        }
        Habit habit = habitTracker.addHabit(name);
        System.out.println("Added Habit: " + habit);
    }

    private static void handleListHabits(HabitTracker habitTracker) {
        List<Habit> habits = habitTracker.getHabits();
        if (habits.isEmpty()) {
            System.out.println("No habits tracked yet.");
            return;
        }
        System.out.println("--- Habits & Streaks ---");
        for (Habit habit : habits) {
            System.out.println(habit);
        }
    }

    private static void handleMarkHabitDoneToday(Scanner scanner, HabitTracker habitTracker) {
        System.out.print("Enter habit ID to mark done today: ");
        try {
            int id = Integer.parseInt(scanner.nextLine().trim());
            System.out.println(habitTracker.markHabitDoneToday(id));
        } catch (NumberFormatException ex) {
            System.out.println("Error: Please enter a valid numeric habit ID.");
        }
    }

    private static void handleSimulateHabitDate(Scanner scanner, HabitTracker habitTracker) {
        System.out.print("Enter habit ID: ");
        int id;
        try {
            id = Integer.parseInt(scanner.nextLine().trim());
        } catch (NumberFormatException ex) {
            System.out.println("Error: Please enter a valid numeric habit ID.");
            return;
        }

        System.out.print("Enter completion date (YYYY-MM-DD): ");
        try {
            LocalDate date = LocalDate.parse(scanner.nextLine().trim());
            System.out.println(habitTracker.markHabitDoneOnDate(id, date));
        } catch (DateTimeParseException ex) {
            System.out.println("Error: Invalid date format. Use YYYY-MM-DD.");
        }
    }
}