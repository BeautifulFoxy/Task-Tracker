package entities;

public class Task {
    private final int id;
    private String description;
    private boolean isDone;
    private final int userId;

    public Task(int id, String description, int userId) {
        this.id = id;
        this.description = description;
        this.isDone = false;
        this.userId = userId;
    }

    public int getId() {
        return id;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public boolean isDone() {
        return isDone;
    }

    public void setDone(boolean done) {
        isDone = done;
    }

    public int getUserId() {
        return userId;
    }

    @Override
    public String toString() {
        return id + ". [" + (isDone ? "X" : " ") + "] " + description;
    }
}
