import java.util.ArrayList;

public class User {

    private String username;
    private String password;

    private ArrayList<ToDoItem> toDoItems;

    public User(String username, String password) {
        this.username = username;
        this.password = password;

        this.toDoItems = new ArrayList<>();
    }

    public ArrayList<ToDoItem> getToDoItems() {
        return toDoItems;
    }

    // Other fields, getters, setters, and methods...
}