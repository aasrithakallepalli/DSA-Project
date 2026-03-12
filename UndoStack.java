import java.util.Stack;

public class UndoStack {

    Stack<Task> undoStack = new Stack<>();

    public void push(Task task) {
        undoStack.push(task);
    }

    public Task undo() {

        if(undoStack.isEmpty()) {
            System.out.println("Nothing to undo.");
            return null;
        }

        return undoStack.pop();
    }
}