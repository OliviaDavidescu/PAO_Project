package Repositories;

import Products.DailyMenu;
import Config.DBConfig;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class DailyMenuRepository {
    public void createDailyMenu(DailyMenu dailyMenu) {
        try (Connection connection = DBConfig.getDatabaseConnection();
             PreparedStatement preparedStatement = connection.prepareStatement(
                     "INSERT INTO products (name, price, description, type, first_course, main_course) " +
                             "VALUES (?, ?, ?, ?, ?, ?)")) {

            preparedStatement.setString(1, dailyMenu.getName());
            preparedStatement.setDouble(2, dailyMenu.getPrice());
            preparedStatement.setString(3, dailyMenu.getDescription());
            preparedStatement.setString(4, "DailyMenu");
            preparedStatement.setString(5, dailyMenu.getFirstCourse());
            preparedStatement.setString(6, dailyMenu.getMainCourse());

            preparedStatement.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public DailyMenu getDailyMenuById(int id) {
        try (Connection connection = DBConfig.getDatabaseConnection();
             PreparedStatement preparedStatement = connection.prepareStatement(
                     "SELECT * FROM daily_menus WHERE id = ?")) {

            preparedStatement.setInt(1, id);
            ResultSet resultSet = preparedStatement.executeQuery();

            if (resultSet.next()) {
                String name = resultSet.getString("name");
                double price = resultSet.getDouble("price");
                String description = resultSet.getString("description");
                String firstCourse = resultSet.getString("first_course");
                String mainCourse = resultSet.getString("main_course");

                return new DailyMenu(name, price, description, firstCourse, mainCourse);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }

    public List<DailyMenu> getAllDailyMenus() {
        List<DailyMenu> dailyMenus = new ArrayList<>();
        try (Connection connection = DBConfig.getDatabaseConnection();
             PreparedStatement preparedStatement = connection.prepareStatement(
                     "SELECT * FROM daily_menus")) {

            ResultSet resultSet = preparedStatement.executeQuery();

            while (resultSet.next()) {
                String name = resultSet.getString("name");
                double price = resultSet.getDouble("price");
                String description = resultSet.getString("description");
                String firstCourse = resultSet.getString("first_course");
                String mainCourse = resultSet.getString("main_course");

                dailyMenus.add(new DailyMenu(name, price, description, firstCourse, mainCourse));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return dailyMenus;
    }

    public void updateDailyMenu(DailyMenu dailyMenu, int id) {
        try (Connection connection = DBConfig.getDatabaseConnection();
             PreparedStatement preparedStatement = connection.prepareStatement(
                     "UPDATE daily_menus SET name = ?, price = ?, description = ?, first_course = ?, main_course = ? WHERE id = ?")) {

            preparedStatement.setString(1, dailyMenu.getName());
            preparedStatement.setDouble(2, dailyMenu.getPrice());
            preparedStatement.setString(3, dailyMenu.getDescription());
            preparedStatement.setString(4, dailyMenu.getFirstCourse());
            preparedStatement.setString(5, dailyMenu.getMainCourse());
            preparedStatement.setInt(6, id);

            preparedStatement.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void deleteDailyMenu(int id) {
        try (Connection connection = DBConfig.getDatabaseConnection();
             PreparedStatement preparedStatement = connection.prepareStatement(
                     "DELETE FROM daily_menus WHERE id = ?")) {

            preparedStatement.setInt(1, id);
            preparedStatement.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
