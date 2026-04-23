import java.util.HashMap;
import java.util.Random;
import java.util.Scanner;

public class UserAuthenticate {
    public static void main(String[] args) {
        HashMap<String, Integer> nameRegistry = new HashMap<>();
        Scanner input = new Scanner(System.in);

        while (nameRegistry.size() < 4) {
            getUserInfo(nameRegistry, input);
        }

        removeUserInfo(nameRegistry, input);

        for (String key : nameRegistry.keySet()) {
            System.out.println(key + ": " + nameRegistry.get(key));
        }
    }

    public static void createAccount(HashMap<String, Integer> nameRegistry, String firstName, String lastName) {
        Random rand = new Random();
        String username = (firstName.substring(0, 1) + lastName).toLowerCase();

        if (nameRegistry.containsKey(username)) {
            System.out.println(username + " is already registered. Try again.");
            return;
        }

        int password = rand.nextInt(9999) + 1;
        while (nameRegistry.containsValue(password)) {
            password = rand.nextInt(9999) + 1;
        }

        nameRegistry.put(username, password);
    }

    public static void getUserInfo(HashMap<String, Integer> nameRegistry, Scanner input) {
        System.out.println("Please enter your First Name: ");
        String firstName = input.nextLine();
        System.out.println("Please enter your Last Name: ");
        String lastName = input.nextLine();

        createAccount(nameRegistry, firstName, lastName);
    }

    public static void removeUserInfo(HashMap<String, Integer> nameRegistry, Scanner input) {
        System.out.println("Please enter the First Name of the user you want to remove: ");
        String firstName = input.nextLine();
        System.out.println("Please enter the Last Name of the user you want to remove: ");
        String lastName = input.nextLine();

        String username = (firstName.substring(0, 1) + lastName).toLowerCase();

        if (nameRegistry.containsKey(username)) {
            nameRegistry.remove(username);
        } else {
            System.out.println(username + " was not found.");
        }
    }
}