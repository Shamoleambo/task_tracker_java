public class MyApp {

    public static void main(String[] args) {
        TaskTracker taskTracker = new TaskTracker();

        taskTracker.markInProgress("6b5c27dc-4d13-4ada-b978-2e6ada21f27b");
        taskTracker.listTasks("All");

        taskTracker.quit();
    }
}
