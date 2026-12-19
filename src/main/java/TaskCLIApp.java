public class TaskCLIApp {

    public static void main(String[] args) {
        try {
            TaskManager taskManager = new TaskManager();

            if (args.length < 1) {
                System.out.println("Usage: task-cli <command> [arguments]");
                return;
            }

            String command = args[0];

            switch (command) {
                case "add":
                    if (args.length < 2) {
                        System.out.println("Usage: task-cli add <description>");
                        return;
                    }
                    String description = args[1];
                    taskManager.addTask(description);
                    System.out.println("Task created successfully");
                    break;
                case "update":
                    if (args.length < 3) {
                        System.out.println("Usage: task-cli update <id> <new description>");
                        return;
                    }
                    String idUpdate = args[1];
                    String newDescription = args[2];
                    taskManager.updateTask(idUpdate, newDescription);
                    System.out.println("Task updated successfully (ID: " + idUpdate + ")");
                    break;
                case "delete":
                    if (args.length < 2) {
                        System.out.println("Usage: task-cli delete <id>");
                        return;
                    }
                    String idDeletion = args[1];
                    taskManager.deleteTask(idDeletion);
                    System.out.println("Task deleted successfully (ID: " + idDeletion + ")");
                    break;
                case "mark-in-progress":
                    if (args.length < 2) {
                        System.out.println("Usage: task-cli mark-in-progress <id>");
                        return;
                    }
                    String idMarkInProgress = args[1];
                    taskManager.markInProgress(idMarkInProgress);
                    System.out.println("Task marked as in progress (ID: " + idMarkInProgress + ")");
                    break;
                case "mark-done":
                    if (args.length < 2) {
                        System.out.println("Usage: task-cli mark-done <id>");
                        return;
                    }
                    String idMarkDone = args[1];
                    taskManager.markDone(idMarkDone);
                    System.out.println("Task marked as Done (ID: " + idMarkDone + ")");
                    break;
                case "list":
                    if (args.length < 2) {
                        taskManager.listTasks("All");
                    } else {
                        Status filterStatus;
                        try {
                            filterStatus = Status.valueOf(args[1].toUpperCase().replace("-", "_"));
                        } catch (IllegalArgumentException e) {
                            System.out.println("Invalid Status: " + args[1]);
                            return;
                        }
                        taskManager.listTasks(filterStatus.toString());
                    }
                    break;
                default:
                    System.out.println("Unknown command: " + command);
                    break;
            }
            taskManager.saveTasks();
        } catch (IllegalArgumentException e) {
            System.err.println("Error: " + e.getMessage());
            System.exit(1);
        }
    }
}
