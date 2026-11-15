package java_edition.src.ru.webstudio.model;

public class Assignment {
    private final Task task;
    private final Executor executor;

    public Assignment(Task task, Executor executor) {
        this.task = task;
        this.executor = executor;
    }

    public Task getTask() { return task; }
    public Executor getExecutor() { return executor; }
}
