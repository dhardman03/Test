public class ToDoItem {

    private String description;
    private boolean isDone;

    // Constructor
    public ToDoItem(String description) {
        this.description = description;
        this.isDone = false;
    }

    // Getter for description
    public String getDescription() {
        return description;
    }

    // Setter for description
    public void setDescription(String description) {
        this.description = description;
    }

    // Getter for isDone
    public boolean isDone() {
        return isDone;
    }

    // Setter for isDone
    public void setDone(boolean isDone) {
        this.isDone = isDone;
    }
}
