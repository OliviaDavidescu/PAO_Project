package Service;

import java.util.Scanner;
import Menu.*;
import Users.Client;
import Users.Driver;
import java.util.List;
import java.util.Arrays;
import Products.*;

public class AppMenu {
    private Scanner scanner;
    private RestaurantService restaurantService;
    private OrderService orderService;
    private UserService userService;
    private MenuService menuService;
    private Client loggedInClient;

    public AppMenu(RestaurantService restaurantService, OrderService orderService, UserService userService, MenuService menuService) {
        this.scanner = new Scanner(System.in);
        this.restaurantService = restaurantService;
        this.orderService = orderService;
        this.userService = userService;
        this.menuService = menuService;
    }

    public void displayMenu() {
        while (true) {
            System.out.println("\nWelcome to the Delivery App!");
            if (loggedInClient == null) {
                System.out.println("1. Are you a new client? Register here!");
                System.out.println("2. Login");
                System.out.println("3. Exit");
                System.out.print("Please select an option: ");
            } else {
                System.out.println("1. View Account");
                System.out.println("2. Update Account Information");
                System.out.println("3. Delete Account");
                System.out.println("4. Browse Restaurants");
                System.out.println("5. Place an order");
                System.out.println("6. Exit");
                System.out.print("Please select an option: ");
            }

            int choice = scanner.nextInt();
            scanner.nextLine();

            if (loggedInClient == null) {
                switch (choice) {
                    case 1:
                        userService.registerClient(scanner);
                        AuditService.logAction("register");
                        break;
                    case 2:
                        loggedInClient = userService.login(scanner);
                        AuditService.logAction("login");
                        break;
                    case 3:
                        System.out.println("Exiting the application. Goodbye!");
                        scanner.close();
                        return;
                    default:
                        System.out.println("Invalid choice. Please try again.");
                }
            } else {
                switch (choice) {
                    case 1:
                        userService.viewAccount(loggedInClient);
                        AuditService.logAction("viewAccount");
                        break;
                    case 2:
                        userService.updateAccount(loggedInClient, scanner);
                        AuditService.logAction("updateAccount");
                        break;
                    case 3:
                        userService.deleteAccount(loggedInClient);
                        loggedInClient = null;
                        break;
                    case 4:
                        List<Restaurant> restaurants = restaurantService.getRestaurants();
                        System.out.println("Restaurants:");
                        for (int i = 0; i < restaurants.size(); i++) {
                            System.out.println((i + 1) + ". " + restaurants.get(i).getName());
                        }
                        System.out.print("Select a restaurant (0 to go back): ");
                        int restaurantChoice = scanner.nextInt();
                        scanner.nextLine();
                        if (restaurantChoice == 0) {
                            break;
                        }
                        if (restaurantChoice > 0 && restaurantChoice <= restaurants.size()) {
                            Restaurant selectedRestaurant = restaurants.get(restaurantChoice - 1);
                            List<Product> products = restaurantService.getProductsForRestaurant(selectedRestaurant.getName());
                            System.out.println("Menu for " + selectedRestaurant.getName() + ":");
                            for (Product product : products) {
                                System.out.println(product);
                            }
                        } else {
                            System.out.println("Invalid restaurant choice.");
                        }
                        AuditService.logAction("browseRestaurants");
                        break;
                    case 5:
                        orderService.placeOrder();
                        AuditService.logAction("placeOrder");
                    case 6:
                        System.out.println("Exiting the application. Goodbye!");
                        scanner.close();
                        return;
                    default:
                        System.out.println("Invalid choice. Please try again.");
                }
            }
        }
    }
}