package Repositories;

import Menu.Menu;
import java.sql.*;
import Config.DBConfig;
import java.util.ArrayList;
import java.util.List;
import Products.*;

public class MenuRepository {

    public void createMenu(Menu menu) {
        try (Connection connection = DBConfig.getDatabaseConnection();
             PreparedStatement preparedStatement = connection.prepareStatement(
                     "INSERT INTO menus (name, restaurant_id) VALUES (?, ?)", Statement.RETURN_GENERATED_KEYS)) {

            preparedStatement.setString(1, menu.getName());
            preparedStatement.setInt(2, menu.getRestaurantId());

            preparedStatement.executeUpdate();

            ResultSet generatedKeys = preparedStatement.getGeneratedKeys();
            if (generatedKeys.next()) {
                menu.setId(generatedKeys.getInt(1));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void addProductToMenu(int menuId, String productName) {
        try (Connection connection = DBConfig.getDatabaseConnection();
             PreparedStatement preparedStatement = connection.prepareStatement(
                     "INSERT INTO menu_items (menu_id, product_name) VALUES (?, ?)")) {

            preparedStatement.setInt(1, menuId);
            preparedStatement.setString(2, productName);

            preparedStatement.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public List<Menu> getMenusFromRestaurant(int restaurantId) {
        List<Menu> menus = new ArrayList<>();
        try (Connection connection = DBConfig.getDatabaseConnection();
             PreparedStatement preparedStatement = connection.prepareStatement(
                     "SELECT * FROM menus WHERE restaurant_id = ?")) {

            preparedStatement.setInt(1, restaurantId);
            ResultSet resultSet = preparedStatement.executeQuery();

            while (resultSet.next()) {
                int menuId = resultSet.getInt("id");
                String menuName = resultSet.getString("name");

                // Pentru fiecare meniu gasit, adaugam un obiect Menu in lista de meniuri
                Menu menu = new Menu(menuId, menuName);
                menus.add(menu);

                // Obtinem produsele asociate meniului
                List<Product> products = getProductsForMenu(menuId);
                menu.setProducts(products);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return menus;
    }

    public List<Product> getProductsForMenu(int menuId) {
        List<Product> products = new ArrayList<>();
        try (Connection connection = DBConfig.getDatabaseConnection();
             PreparedStatement preparedStatement = connection.prepareStatement(
                     "SELECT * FROM products WHERE menu_id = ?")) {

            preparedStatement.setInt(1, menuId);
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

    public void updateMenu(Menu menu) {
        try (Connection connection = DBConfig.getDatabaseConnection();
             PreparedStatement preparedStatement = connection.prepareStatement(
                     "UPDATE menus SET name = ?, restaurant_id = ? WHERE id = ?")) {

            preparedStatement.setString(1, menu.getName());
            preparedStatement.setInt(2, menu.getRestaurantId());
            preparedStatement.setInt(3, menu.getId());

            preparedStatement.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void deleteMenu(int menuId) {
        try (Connection connection = DBConfig.getDatabaseConnection();
             PreparedStatement preparedStatement = connection.prepareStatement(
                     "DELETE FROM menus WHERE id = ?")) {

            preparedStatement.setInt(1, menuId);

            preparedStatement.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
