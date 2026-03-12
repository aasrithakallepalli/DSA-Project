import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        LoginSystem login = new LoginSystem();
        TaskManager manager = new TaskManager();
        ReminderQueue reminders = new ReminderQueue();
        UndoStack undoStack = new UndoStack();

        System.out.println("===== TASK HERO SYSTEM =====");

        while(true) {

            System.out.println("\n1.Register");
            System.out.println("2.Login");
            System.out.println("3.Exit");

            int choice = sc.nextInt();
            sc.nextLine();

            if(choice == 1) {

                login.register(sc);

            }

            else if(choice == 2) {

                if(login.login(sc)) {

                    while(true) {

                        System.out.println("\n--- TASK MENU ---");
                        System.out.println("1.Add Task");
                        System.out.println("2.Delete Task");
                        System.out.println("3.View Tasks");
                        System.out.println("4.Search Task");
                        System.out.println("5.Sort Tasks");
                        System.out.println("6.Add Reminder");
                        System.out.println("7.Show Reminder");
                        System.out.println("8.Undo Delete");
                        System.out.println("9.Logout");

                        int op = sc.nextInt();
                        sc.nextLine();

                        if(op == 1) {

                            System.out.print("Task ID: ");
                            int id = sc.nextInt();
                            sc.nextLine();

                            System.out.print("Title: ");
                            String title = sc.nextLine();

                            System.out.print("Category: ");
                            String cat = sc.nextLine();

                            System.out.print("Priority: ");
                            String pr = sc.nextLine();

                            System.out.print("Date: ");
                            String date = sc.nextLine();

                            Task t = new Task(id,title,cat,pr,date);

                            manager.addTask(t);
                        }

                        else if(op == 2) {

                            System.out.print("Enter task id: ");
                            int id = sc.nextInt();

                            undoStack.push(new Task(id,"Deleted","-","-","-"));

                            manager.deleteTask(id);
                        }

                        else if(op == 3) {

                            manager.displayTasks();
                        }

                        else if(op == 4) {

                            System.out.print("Enter task id: ");
                            int id = sc.nextInt();

                            manager.searchTask(id);
                        }

                        else if(op == 5) {

                            manager.sortTasks();
                        }

                        else if(op == 6) {

                            System.out.print("Task ID: ");
                            int id = sc.nextInt();
                            sc.nextLine();

                            Task t = new Task(id,"Reminder","-","-","-");

                            reminders.addReminder(t);
                        }

                        else if(op == 7) {

                            reminders.showReminder();
                        }

                        else if(op == 8) {

                            Task t = undoStack.undo();

                            if(t != null) {
                                manager.addTask(t);
                            }
                        }

                        else if(op == 9) {

                            break;
                        }

                    }

                }

            }

            else if(choice == 3) {

                System.out.println("Exiting...");
                break;
            }

        }

    }

}