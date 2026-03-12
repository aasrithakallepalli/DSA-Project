public class Task {

    int id;
    String title;
    String category;
    String priority;
    String date;

    public Task(int id, String title, String category, String priority, String date) {
        this.id = id;
        this.title = title;
        this.category = category;
        this.priority = priority;
        this.date = date;
    }

    public void display() {
        System.out.println("ID: " + id +
                " | Task: " + title +
                " | Category: " + category +
                " | Priority: " + priority +
                " | Date: " + date);
    }
}