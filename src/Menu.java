package src;

import src.entities.User;

import java.util.Scanner;

public class Menu {
    public Scanner scanner;
    public UserManager userManager;

    public Menu() {
        scanner = new Scanner(System.in);
        userManager = new UserManager(10);
        userManager.initStorage();
    }

    public void showMainMenu() {
        while (true) {
            System.out.println("------ Manager User System ------");
            System.out.println("1: Add new user");
            System.out.println("2: Show list user");
            System.out.println("3: Delete user by id");
            System.out.println("4: Find user by name");
            System.out.println("5: Update user");
            System.out.println("0: Exist");
            int choice = Integer.parseInt(scanner.nextLine());
            controlMenu(choice);
        }
    }

    public User getNewUser() {
        System.out.println("Enter name");
        String name = scanner.nextLine();
        System.out.println("Enter email");
        String email = scanner.nextLine();
        System.out.println("Enter phone");
        String phone = scanner.nextLine();
        System.out.println("Enter address");
        String address = scanner.nextLine();
        User user = new User(name, email, phone, address);
        user.setRole(1);
        return user;
    }

    public void controlMenu(int choice) {
        if (choice == 0) {
            System.out.println("Existing............!");
            System.exit(0);
        }
        switch (choice) {
            case 1:
                User user = getNewUser();
                userManager.addUser(user);
                break;
            case 2:
                userManager.showList();
                break;

        }
    }
}
