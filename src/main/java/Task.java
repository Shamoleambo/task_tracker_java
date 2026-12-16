import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class Task {
    private static int lastId = 0; // Static variable to keep track of the last ID assigned
    private int id;
    private String description;
    private Status status;
    private String createdAt;
    private String updatedAt;
    private final DateTimeFormatter DTF = DateTimeFormatter.ofPattern("yyyy-MM-dd'T'HH-mm-ss");

    public Task(String description) {
        this.id = ++lastId;
        this.description = description;
        this.status = Status.TODO;
        this.createdAt = LocalDateTime.now().format(this.DTF);
        this.updatedAt = LocalDateTime.now().format(this.DTF);
    }

    public int getId() {
        return this.id;
    }

    public Status getStatus() {
        return this.status;
    }

    public void markInProgress() {
        this.status = Status.IN_PROGRESS;
        this.updatedAt = LocalDateTime.now().format(this.DTF);
    }

    public void markDone() {
        this.status = Status.DONE;
        this.updatedAt = LocalDateTime.now().format(this.DTF);
    }

    public void updateDescription(String description) {
        this.description = description;
        this.updatedAt = LocalDateTime.now().format(this.DTF);
    }

    public String toJson() {
        return "{\"id\":\"" + this.id + "\", \"description\":\"" + this.description.strip() + "\", \"status\":\"" + this.status.toString() + "\", \"createdAt\":\"" + this.createdAt.strip() + "\", \"updatedAt\":\"" + this.updatedAt.strip() + "\"}";
    }

    public static Task fromJson(String json) {
        String[] json1 = json.replace("{", "")
                .replace("}", "").replace("\"", "")
                .replace(":", ",").split(",");

        String id = json1[1].strip();
        String description = json1[3];
        String statusString = json1[5].strip();
        String createdAt = json1[7];
        String updatedAt = json1[9];

        Status status;

        if (statusString.equals("Todo")) {
            status = Status.TODO;
        } else if (statusString.equals("In progress")) {
            status = Status.IN_PROGRESS;
        } else {
            status = Status.DONE;
        }

        Task task = new Task(description);
        task.id = Integer.parseInt(id);
        task.status = status;
        task.createdAt = createdAt;
        task.updatedAt = updatedAt;

        if (Integer.parseInt(id) > lastId) {
            lastId = Integer.parseInt(id);
        }

        return task;
    }

    @Override
    public String toString() {
        return "id: " + this.id + ", description: " + this.description.strip() + ", status: " +
                this.status + ", createdAt: " + this.createdAt + ", updatedAt: " + this.updatedAt;
    }

}
