public class TaskCLIApp {

    public static void main(String[] args) {
        TaskManager taskManager = new TaskManager();

        if (args.length < 1) {
            System.out.println("Usage: TaskCLIApp <command> [arguments]");
            return;
        }

        String command = args[0];

        switch (command) {
            case "add":
                if (args.length < 2) {
                    System.out.println("Usage: TaskCLIApp add <description>");
                    return;
                }
                String description = args[1];
                taskManager.addTask(description);
                break;
        }
    }
}
