import Menu.*;
import Products.*;
import Service.*;
import Repositories.*;

public class Main {
    public static void main(String[] args) {
        DailyMenuRepository dailyMenuRepository = new DailyMenuRepository();
        BeveragesRepository beveragesRepository = new BeveragesRepository();
        DessertRepository dessertRepository = new DessertRepository();
        RestaurantRepository restaurantRepository = new RestaurantRepository();
        MenuRepository menuRepository = new MenuRepository();

        // Creare produse pentru restaurante
        Beverages coffee = new Beverages("Coffee", 2.5, "Freshly brewed coffee", "medium", true);
        beveragesRepository.createBeverages(coffee);
        Beverages tea = new Beverages("Tea", 2.0, "Assorted tea varieties", "large", false);
        beveragesRepository.createBeverages(tea);
        DailyMenu dailySpecial = new DailyMenu("Daily Special", 10.99, "Chef's special of the day", "Soup", "Grilled Chicken");
        dailyMenuRepository.createDailyMenu(dailySpecial);
        Dessert cheesecake = new Dessert("Cheesecake", 5.99, "Creamy cheesecake with graham cracker crust", "one slice", true);
        dessertRepository.createDessert(cheesecake);

        Beverages hotchocolate = new Beverages("Hot Chocolate", 3.5, "Creamy Dark Hot Chocolate", "small", true);
        beveragesRepository.createBeverages(hotchocolate);
        Beverages icetea = new Beverages("Ice Tea", 2.5, "Cool Berries Tea", "large", false);
        beveragesRepository.createBeverages(icetea);
        DailyMenu specialOfTheDay = new DailyMenu("Special Menu of the Day", 13.99, "Chef's special of the day", "Soup", "Ceaser Salad");
        dailyMenuRepository.createDailyMenu(specialOfTheDay);
        Dessert lavacake = new Dessert("Lavacake", 7.99, "Delicious Lavacake with vanilla icecream", "one", false);
        dessertRepository.createDessert(lavacake);
        Dessert tiramisu = new Dessert("Tiramisu", 6.99, "Delicious Tiramisu with Mascarpone, Ladyfingers and Cocoa", "one slice", false);
        dessertRepository.createDessert(tiramisu);

        Product[] products = new Product[9];
        products[0] = coffee;
        products[1] = tea;
        products[2] = dailySpecial;
        products[3] = cheesecake;

        products[4] = hotchocolate;
        products[5] = icetea;
        products[6] = specialOfTheDay;
        products[7] = lavacake;
        products[8] = tiramisu;

        // Creare restaurante
        Restaurant restaurant1 = new Restaurant("Corner Bistro", "123 Main St");
        restaurantRepository.createRestaurant(restaurant1);

        Menu drinksMenu1 = new Menu("Drinks", restaurant1.getId());
        menuRepository.createMenu(drinksMenu1);
        menuRepository.addProductToMenu(drinksMenu1.getId(), coffee.getName());
        menuRepository.addProductToMenu(drinksMenu1.getId(), tea.getName());

        Menu dessertsMenu1 = new Menu("Desserts", restaurant1.getId());
        menuRepository.createMenu(dessertsMenu1);
        menuRepository.addProductToMenu(dessertsMenu1.getId(), cheesecake.getName());

        Menu dailyMenu1 = new Menu("Daily Specials", restaurant1.getId());
        menuRepository.createMenu(dailyMenu1);
        menuRepository.addProductToMenu(dailyMenu1.getId(), dailySpecial.getName());

        restaurantRepository.addMenuToRestaurant(restaurant1.getId(), drinksMenu1);
        restaurantRepository.addMenuToRestaurant(restaurant1.getId(), dessertsMenu1);
        restaurantRepository.addMenuToRestaurant(restaurant1.getId(), dailyMenu1);

        Restaurant restaurant2 = new Restaurant("Loki's Pub", "410 Main St");
        restaurantRepository.createRestaurant(restaurant2);

        Menu drinksMenu2 = new Menu("Drinks", restaurant2.getId());
        menuRepository.createMenu(drinksMenu2);
        menuRepository.addProductToMenu(drinksMenu2.getId(), hotchocolate.getName());
        menuRepository.addProductToMenu(drinksMenu2.getId(), icetea.getName());

        Menu dessertsMenu2 = new Menu("Desserts", restaurant2.getId());
        menuRepository.createMenu(dessertsMenu2);
        menuRepository.addProductToMenu(dessertsMenu2.getId(), lavacake.getName());
        menuRepository.addProductToMenu(dessertsMenu2.getId(), tiramisu.getName());

        Menu dailyMenu2 = new Menu("Daily Specials", restaurant2.getId());
        menuRepository.createMenu(dailyMenu2);
        menuRepository.addProductToMenu(dailyMenu2.getId(), specialOfTheDay.getName());

        restaurantRepository.addMenuToRestaurant(restaurant2.getId(), drinksMenu2);
        restaurantRepository.addMenuToRestaurant(restaurant2.getId(), dessertsMenu2);
        restaurantRepository.addMenuToRestaurant(restaurant2.getId(), dailyMenu2);

        RestaurantService restaurantService = new RestaurantService(restaurantRepository, menuRepository);
        OrderService orderService = new OrderService(products);
        UserService userService = new UserService();
        MenuService menuService = new MenuService(menuRepository);

        AppMenu appMenu = new AppMenu(restaurantService, orderService, userService, menuService);
        appMenu.displayMenu();








/*
        // R1
        Restaurant restaurant = new Restaurant("Corner Bistro");
        Menu drinksMenu = new Menu();
        drinksMenu.addItem(coffee);
        drinksMenu.addItem(tea);
        restaurant.addMenu("Drinks", drinksMenu);

        Menu dailyMenu = new Menu();
        dailyMenu.addItem(dailySpecial);
        restaurant.addMenu("Daily Specials", dailyMenu);

        Menu dessertMenu = new Menu();
        dessertMenu.addItem(cheesecake);
        restaurant.addMenu("Desserts", dessertMenu);

        // R2
        Restaurant restaurant2 = new Restaurant("Loki's Pub");
        Menu drinksMenu2 = new Menu();
        drinksMenu2.addItem(hotchocolate);
        drinksMenu2.addItem(icetea);
        restaurant2.addMenu("Drinks", drinksMenu2);

        Menu dailyMenu2 = new Menu();
        dailyMenu2.addItem(specialOfTheDay);
        restaurant2.addMenu("Daily Specials", dailyMenu2);

        Menu dessertMenu2 = new Menu();
        dessertMenu2.addItem(lavacake);
        dessertMenu2.addItem(tiramisu);
        restaurant2.addMenu("Desserts", dessertMenu2);

        RestaurantService restaurantService = new RestaurantService();
        restaurantService.addRestaurant(restaurant);
        restaurantService.addRestaurant(restaurant2);

        OrderService orderService = new OrderService(products);
        UserService userService = new UserService();

        AppMenu appMenu = new AppMenu(restaurantService, orderService, userService);
        appMenu.displayMenu();
*/
        /*
        // Crearea unui restaurant
        Restaurant restaurant = new Restaurant("Corner Bistro", "123 Main St");
        restaurantRepository.createRestaurant(restaurant);

        // Obținerea ID-ului restaurantului
        int restaurantId = restaurantRepository.getAllRestaurants().get(0).getId();

        // Crearea unui meniu
        Menu menu = new Menu();
        menuRepository.createMenu("Dinner Menu", restaurantId);

        // Obținerea ID-ului meniului
        int menuId = menuRepository.getAllMenus().get(0).getId();

        // Obținerea ID-ului produsului
        int productId = productRepository.getAllProducts().get(0).getId();

        // Adăugarea produsului în meniu
        menuRepository.addProductToMenu(menuId, productId);

        // Afișarea meniului
        Menu retrievedMenu = menuRepository.getMenuById(menuId);
        retrievedMenu.displayMenu();
*/
    }
}
