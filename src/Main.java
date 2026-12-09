import java.time.LocalDate;
import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        TaskList taskList = new TaskList();
        Scanner scanner = new Scanner(System.in);
        boolean running = true;

        System.out.println("=== TaskForge — Week 1 Console Task Tracker ===");

        while (running) {
            printMenu();
            System.out.print("Choose an option: ");
            String choice = scanner.nextLine().trim();

            switch (choice) {
                case "1" -> handleAddTask(scanner, taskList);
                case "2" -> handleListTasks(taskList);
                case "3" -> handleCompleteTask(scanner, taskList);
                case "4" -> {
                    running = false;
                    System.out.println("Exiting TaskForge. Goodbye!");
                }
                case "5" -> handleDueTodayOrOverdue(taskList);
                default -> System.out.println("Invalid option. Please enter a number from 1 to 5.");
            }
            System.out.println();
        }

        scanner.close();
    }

    private static void printMenu() {
        System.out.println("1) Add task");
        System.out.println("2) List tasks");
        System.out.println("3) Complete task");
        System.out.println("4) Exit");
        System.out.println("5) List tasks due today or overdue (Stretch)");
    }

    private static void handleAddTask(Scanner scanner, TaskList taskList) {
        System.out.print("Enter task title: ");
        String title = scanner.nextLine().trim();
        if (title.isEmpty()) {
            System.out.println("Error: Task title cannot be empty.");
            return;
        }

        String priority = readPriority(scanner);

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

        Task created = taskList.addTask(title, priority, dueDate);
        System.out.println("Added: " + created);
    }

    private static String readPriority(Scanner scanner) {
        while (true) {
            System.out.print("Enter priority (HIGH, MEDIUM, LOW): ");
            String input = scanner.nextLine().trim().toUpperCase();
            if (input.equals("HIGH") || input.equals("MEDIUM") || input.equals("LOW")) {
                return input;
            }
            System.out.println("Please enter HIGH, MEDIUM, or LOW.");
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
            String message = taskList.completeTask(id);
            System.out.println(message);
        } catch (NumberFormatException ex) {
            System.out.println("Error: Please enter a valid numeric task ID.");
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
}