import java.time.LocalDateTime;

public class Task {
    private static int lastId = 0; // Static variable to keep track of the last ID assigned
    private int id;
    private String description;
    private Status status;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;

    public Task(String description) {
        this.id = ++lastId;
        this.description = description;
        this.status = Status.TODO;
        this.createdAt = LocalDateTime.now();
        this.updatedAt = LocalDateTime.now();
    }

    public int getId() {
        return this.id;
    }

    public Status getStatus() {
        return this.status;
    }

    public void markInProgress() {
        this.status = Status.IN_PROGRESS;
        this.updatedAt = LocalDateTime.now();
    }

    public void markDone() {
        this.status = Status.DONE;
        this.updatedAt = LocalDateTime.now();
    }

    public void updateDescription(String description) {
        this.description = description;
        this.updatedAt = LocalDateTime.now();
    }

    public String toJson() {
        return "{\"id\":\"" + this.id + "\", \"description\":\"" + this.description.strip() + "\", \"status\":\"" + this.status.toString() + "\"}";
    }

    public static Task fromJson(String json) {
        String[] json1 = json.replace("{", "")
                .replace("}", "").replace("\"", "")
                .replace(":", ",").split(",");

        String id = json1[1].strip();
        String description = json1[3];
        String statusString = json1[5].strip();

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
