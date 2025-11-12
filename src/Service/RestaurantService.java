package Service;

import Config.DBConfig;
import Products.*;
import Repositories.*;
import Service.*;
import Menu.*;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class RestaurantService {
    private RestaurantRepository restaurantRepository;
    private MenuRepository menuRepository;

    public RestaurantService(MenuRepository menuRepository) {
        this.menuRepository = menuRepository;
    }

    public RestaurantService(RestaurantRepository restaurantRepository, MenuRepository menuRepository) {
        this.restaurantRepository = restaurantRepository;
    }

    public List<Restaurant> getRestaurants() {
        return restaurantRepository.getAllRestaurants();
    }

    public Restaurant findRestaurantByName(String name) {
        return restaurantRepository.getRestaurantByName(name);
    }

    public List<Menu> getMenusForRestaurant(int restaurantId) {
        return menuRepository.getMenusFromRestaurant(restaurantId);
    }

    public Restaurant selectRestaurant(Scanner scanner) {
        System.out.println("Enter the name of the restaurant:");
        String restaurantName = scanner.nextLine();
        Restaurant selectedRestaurant = findRestaurantByName(restaurantName);
        if (selectedRestaurant != null) {
            return selectedRestaurant;
        } else {
            System.out.println("Restaurant not found. Please try again.");
            return null;
        }
    }


    public List<Product> getProductsForRestaurant(String restaurantName) {
        List<Product> products = new ArrayList<>();
        try (Connection connection = DBConfig.getDatabaseConnection();
             PreparedStatement preparedStatement = connection.prepareStatement(
                     "SELECT p.id, p.name, p.price, p.description, p.type, b.size, b.syrup, dm.first_course, dm.main_course, d.serving_size, d.is_vegetarian " +
                             "FROM restaurants r " +
                             "JOIN menus m ON r.id = m.restaurant_id " +
                             "JOIN menu_items mi ON m.id = mi.menu_id " +
                             "JOIN products p ON mi.product_name = p.name " +
                             "LEFT JOIN beverages b ON p.name = b.name " +
                             "LEFT JOIN daily_menus dm ON p.name = dm.name " +
                             "LEFT JOIN desserts d ON p.name = d.name " +
                             "WHERE r.name = ?")) {

            preparedStatement.setString(1, restaurantName);
            ResultSet resultSet = preparedStatement.executeQuery();

            while (resultSet.next()) {
                int productId = resultSet.getInt("id");
                String productName = resultSet.getString("name");
                float price = resultSet.getFloat("price");
                String description = resultSet.getString("description");
                String type = resultSet.getString("type");

                Product product;
                if ("Beverage".equalsIgnoreCase(type)) {
                    String size = resultSet.getString("size");
                    boolean syrup = resultSet.getBoolean("syrup");
                    product = new Beverages(productName, price, description, size, syrup);
                } else if ("DailyMenu".equalsIgnoreCase(type)) {
                    String firstCourse = resultSet.getString("first_course");
                    String mainCourse = resultSet.getString("main_course");
                    product = new DailyMenu(productName, price, description, firstCourse, mainCourse);
                } else {
                    String servingSize = resultSet.getString("serving_size");
                    boolean isVegetarian = resultSet.getBoolean("is_vegetarian");
                    product = new Dessert(productName, price, description, servingSize, isVegetarian);
                }

                products.add(product);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return products;
    }
}
