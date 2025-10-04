package users;

import users.models.User;
import users.useCases.UserUseCase;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        UserUseCase userUseCase = new UserUseCase();
        Scanner scanner = new Scanner(System.in);
        int choice;

        do {
            System.out.println("Welcome to User Registration and Login System");
            System.out.println("1. Register");
            System.out.println("2. Login");
            System.out.println("3. Exit");
            System.out.print("Enter your choice: ");
            choice = scanner.nextInt();
            scanner.nextLine(); // Consume newline

            switch (choice) {
                case 1:
                    System.out.print("Enter name: ");
                    String name = scanner.nextLine();
                    System.out.print("Enter email: ");
                    String email = scanner.nextLine();
                    System.out.print("Enter password: ");
                    String password = scanner.nextLine();
                    User newUser = new User(name, email, password);
                    System.out.println(userUseCase.register(newUser));
                    break;

                case 2:
                    System.out.print("Enter email: ");
                    String loginEmail = scanner.nextLine();
                    System.out.print("Enter password: ");
                    String loginPassword = scanner.nextLine();
                    System.out.println(userUseCase.login(loginEmail, loginPassword));
                    break;

                case 3:
                    System.out.println("Exiting...");
                    break;

                default:
                    System.out.println("Invalid choice. Please try again.");
            }
        } while (choice != 3);

        scanner.close();
    }
}