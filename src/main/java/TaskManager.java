import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class TaskManager {

    private final Path FILE_PATH = Path.of("tasks.json");
    private List<Task> tasks;

    public TaskManager() {
        this.tasks = loadTasks();
    }

    private List<Task> loadTasks() {
        List<Task> storedTasks = new ArrayList<>();

        if (!Files.exists(FILE_PATH)) {
            return new ArrayList<>();
        }

        try {
            String jsonContent = Files.readString(FILE_PATH);
            String[] taskList = jsonContent.replace("[", "").replace("]", "").split("},");

            for (String taskJson : taskList) {
                if (taskJson.isBlank()) return storedTasks;

                if (!taskJson.endsWith("}")) {
                    taskJson = taskJson + "}";
                    storedTasks.add(Task.fromJson(taskJson));
                } else {
                    storedTasks.add(Task.fromJson(taskJson));
                }
            }

        } catch (IOException e) {
            e.printStackTrace();
        }

        return storedTasks;
    }

    public void saveTasks() {
        StringBuilder sb = new StringBuilder();
        sb.append("[\n");

        for (int i = 0; i < this.tasks.size(); i++) {
            sb.append(this.tasks.get(i).toJson());
            if (i < this.tasks.size() - 1) {
                sb.append(",\n");
            }
        }

        sb.append("\n]");

        String jsonContent = sb.toString();
        try {
            Files.writeString(FILE_PATH, jsonContent);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public void addTask(String description) {
        Task newTask = new Task(description);
        this.tasks.add(newTask);
        System.out.println("Task added successfully (ID: " + newTask.getId() + ")");
    }

    public void updateTask(String id, String newDescription) {
        Task task = this.findTask(id).orElseThrow(() -> new IllegalArgumentException("Task with ID " + id + " not found!"));
        task.updateDescription(newDescription);
    }

    public void deleteTask(String id) {
        Task task = this.findTask(id).orElseThrow(() -> new IllegalArgumentException("Task with ID " + id + " not found!"));
        this.tasks.remove(task);
    }

    public void markInProgress(String id) {
        Task task = this.findTask(id).orElseThrow(() -> new IllegalArgumentException("Task with ID " + id + " not found!"));
        task.markInProgress();
    }

    public void markDone(String id) {
        Task task = this.findTask(id).orElseThrow(() -> new IllegalArgumentException("Task with ID " + id + " not found!"));
        task.markDone();
    }

    public void listTasks(String type) {
        for (Task task : this.tasks) {
            String status = task.getStatus().toString().strip();
            if (type.equals("All") || type.equals(status)) {
                System.out.println(task.toString());
            }
        }
    }

    public Optional<Task> findTask(String id) {
        int parsedId;
        try {
            parsedId = Integer.parseInt(id);
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("Invalid task ID: " + id);
        }

        if (parsedId <= 0) {
            throw new IllegalArgumentException("Invalid task ID: " + id);
        }
        return this.tasks.stream().filter(task -> task.getId() == parsedId).findFirst();
    }
}
