import java.util.LinkedList;
import java.util.Queue;

public class ReminderQueue {

    Queue<Task> reminderQueue = new LinkedList<>();

    public void addReminder(Task task) {
        reminderQueue.add(task);
        System.out.println("Reminder Added!");
    }

    public void showReminder() {

        if(reminderQueue.isEmpty()) {
            System.out.println("No reminders.");
            return;
        }

        Task t = reminderQueue.poll();

        System.out.println("Reminder for task:");
        t.display();
    }
}