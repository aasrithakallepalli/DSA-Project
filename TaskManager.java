import java.util.Collections;
import java.util.Comparator;
import java.util.LinkedList;

public class TaskManager {

    LinkedList<Task> tasks = new LinkedList<>();

    public void addTask(Task task) {
        tasks.add(task);
        System.out.println("Task Added Successfully!");
    }

    public void deleteTask(int id) {

        tasks.removeIf(t -> t.id == id);

        System.out.println("Task Deleted!");
    }

    public void displayTasks() {

        if(tasks.isEmpty()) {
            System.out.println("No tasks available.");
            return;
        }

        for(Task t : tasks) {
            t.display();
        }
    }

    public void searchTask(int id) {

        for(Task t : tasks) {
            if(t.id == id) {
                t.display();
                return;
            }
        }

        System.out.println("Task not found.");
    }

    public void sortTasks() {

        Collections.sort(tasks, Comparator.comparing(t -> t.priority));

        System.out.println("Tasks Sorted by Priority!");
    }
}