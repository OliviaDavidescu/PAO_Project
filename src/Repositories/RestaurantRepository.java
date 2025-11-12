package Repositories;

import Config.DBConfig;
import Menu.*;
import Products.Beverages;
import Products.DailyMenu;
import Products.Dessert;
import Products.Product;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class RestaurantRepository {

    public void createRestaurant(Restaurant restaurant) {
        try (Connection connection = DBConfig.getDatabaseConnection();
             PreparedStatement preparedStatement = connection.prepareStatement(
                     "INSERT INTO restaurants (name, address) VALUES (?, ?)", Statement.RETURN_GENERATED_KEYS)) {

            preparedStatement.setString(1, restaurant.getName());
            preparedStatement.setString(2, restaurant.getAddress());

            preparedStatement.executeUpdate();

            ResultSet generatedKeys = preparedStatement.getGeneratedKeys();
            if (generatedKeys.next()) {
                restaurant.setId(generatedKeys.getInt(1));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void addMenuToRestaurant(int restaurantId, Menu menu) {
        try (Connection connection = DBConfig.getDatabaseConnection();
             PreparedStatement preparedStatement = connection.prepareStatement(
                     "INSERT INTO menus (name, restaurant_id) VALUES (?, ?)", Statement.RETURN_GENERATED_KEYS)) {

            preparedStatement.setString(1, menu.getName());
            preparedStatement.setInt(2, restaurantId);

            preparedStatement.executeUpdate();

            ResultSet generatedKeys = preparedStatement.getGeneratedKeys();
            if (generatedKeys.next()) {
                menu.setId(generatedKeys.getInt(1));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public List<Restaurant> getAllRestaurants() {
        List<Restaurant> restaurants = new ArrayList<>();
        try (Connection connection = DBConfig.getDatabaseConnection();
             Statement statement = connection.createStatement();
             ResultSet resultSet = statement.executeQuery("SELECT * FROM restaurants")) {

            while (resultSet.next()) {
                int id = resultSet.getInt("id");
                String name = resultSet.getString("name");
                String address = resultSet.getString("address");

                Restaurant restaurant = new Restaurant(name, address);
                restaurants.add(restaurant);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return restaurants;
    }

    public Restaurant getRestaurantByName(String name) {
        try (Connection connection = DBConfig.getDatabaseConnection();
             PreparedStatement preparedStatement = connection.prepareStatement(
                     "SELECT * FROM restaurants WHERE name = ?")) {

            preparedStatement.setString(1, name);
            ResultSet resultSet = preparedStatement.executeQuery();

            if (resultSet.next()) {
                int id = resultSet.getInt("id");
                String address = resultSet.getString("address");

                return new Restaurant(name, address);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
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
                             "LEFT JOIN beverages b ON p.id = b.product_id " +
                             "LEFT JOIN dailymenus dm ON p.id = dm.product_id " +
                             "LEFT JOIN desserts d ON p.id = d.product_id " +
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
                switch (type.toLowerCase()) {
                    case "beverage":
                        String size = resultSet.getString("size");
                        boolean syrup = resultSet.getBoolean("syrup");
                        product = new Beverages(productName, price, description, size, syrup);
                        break;
                    case "dailymenu":
                        String firstCourse = resultSet.getString("first_course");
                        String mainCourse = resultSet.getString("main_course");
                        product = new DailyMenu(productName, price, description, firstCourse, mainCourse);
                        break;
                    case "dessert":
                        String servingSize = resultSet.getString("serving_size");
                        boolean isVegetarian = resultSet.getBoolean("is_vegetarian");
                        product = new Dessert(productName, price, description, servingSize, isVegetarian);
                        break;
                    default:
                        product = new Product(productName, price, description);
                }

                products.add(product);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return products;
    }

    public void updateRestaurant(Restaurant restaurant) {
        try (Connection connection = DBConfig.getDatabaseConnection();
             PreparedStatement preparedStatement = connection.prepareStatement(
                     "UPDATE restaurants SET name = ?, address = ? WHERE id = ?")) {

            preparedStatement.setString(1, restaurant.getName());
            preparedStatement.setString(2, restaurant.getAddress());
            preparedStatement.setInt(3, restaurant.getId());

            preparedStatement.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void deleteRestaurant(int restaurantId) {
        try (Connection connection = DBConfig.getDatabaseConnection();
             PreparedStatement preparedStatement = connection.prepareStatement(
                     "DELETE FROM restaurants WHERE id = ?")) {

            preparedStatement.setInt(1, restaurantId);

            preparedStatement.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
