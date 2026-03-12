import java.util.HashMap;
import java.util.Scanner;

public class LoginSystem {

    private HashMap<String, String> users = new HashMap<>();

    public void register(Scanner sc) {
        System.out.print("Enter username: ");
        String user = sc.nextLine();

        System.out.print("Enter password: ");
        String pass = sc.nextLine();

        users.put(user, pass);

        System.out.println("Registration successful!");
    }

    public boolean login(Scanner sc) {
        System.out.print("Username: ");
        String user = sc.nextLine();

        System.out.print("Password: ");
        String pass = sc.nextLine();

        if(users.containsKey(user) && users.get(user).equals(pass)) {
            System.out.println("Login successful!");
            return true;
        }

        System.out.println("Invalid credentials!");
        return false;
    }
}