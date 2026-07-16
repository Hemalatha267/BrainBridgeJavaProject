import brainbridge.menu.AdminMenu;
import brainbridge.menu.StudentMenu;
import brainbridge.model.User;
import brainbridge.service.UserService;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        UserService userService = new UserService();

        int choice;

        do {

            System.out.println("\n========== BrainBridge ==========");
            System.out.println("1. Register");
            System.out.println("2. Login");
            System.out.println("3. Exit");
            System.out.print("Enter your choice: ");

            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1:

                    User user = new User();

                    System.out.print("Enter Name: ");
                    user.setName(sc.nextLine());

                    System.out.print("Enter Email: ");
                    user.setEmail(sc.nextLine());

                    System.out.print("Enter Password: ");
                    user.setPassword(sc.nextLine());

                    System.out.print("Enter Roll Number: ");
                    user.setRollNo(sc.nextLine());

                    System.out.print("Enter Department: ");
                    user.setDepartment(sc.nextLine());

                    System.out.print("Enter Semester: ");
                    user.setSemester(sc.nextInt());
                    sc.nextLine();

                    user.setRole("STUDENT");

                    if (userService.register(user)) {

                        System.out.println("\nRegistration Successful!");

                    } else {

                        System.out.println("\nRegistration Failed!");

                    }

                    break;

                case 2:

                    System.out.print("Enter Email: ");
                    String email = sc.nextLine();

                    System.out.print("Enter Password: ");
                    String password = sc.nextLine();

                    User loggedUser = userService.login(email, password);

                    if (loggedUser != null) {

                        System.out.println("\nLogin Successful!");
                        System.out.println("Welcome " + loggedUser.getName());

                        if (loggedUser.getRole().equalsIgnoreCase("ADMIN")) {

                            AdminMenu adminMenu = new AdminMenu();
                            adminMenu.showMenu();

                        } else {

                            StudentMenu studentMenu = new StudentMenu();
                            studentMenu.showMenu(loggedUser.getUserId());

                        }

                    } else {

                        System.out.println("\nInvalid Email or Password!");

                    }

                    break;

                case 3:

                    System.out.println("\nThank You for using BrainBridge!");
                    break;

                default:

                    System.out.println("\nInvalid Choice!");

            }

        } while (choice != 3);

        sc.close();
    }
}