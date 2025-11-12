package Repositories;

import Products.Beverages;
import Config.DBConfig;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class BeveragesRepository {
    public void createBeverages(Beverages beverages) {
        try (Connection connection = DBConfig.getDatabaseConnection();
             PreparedStatement preparedStatement = connection.prepareStatement(
                     "INSERT INTO products (name, price, description, type, size, syrup) " +
                             "VALUES (?, ?, ?, ?, ?, ?)")) {

            preparedStatement.setString(1, beverages.getName());
            preparedStatement.setDouble(2, beverages.getPrice());
            preparedStatement.setString(3, beverages.getDescription());
            preparedStatement.setString(4, "Beverages");
            preparedStatement.setString(5, beverages.getMeasure());
            preparedStatement.setBoolean(6, beverages.hasSyrup());

            preparedStatement.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public Beverages getBeverageById(int id) {
        try (Connection connection = DBConfig.getDatabaseConnection();
             PreparedStatement preparedStatement = connection.prepareStatement(
                     "SELECT * FROM beverages WHERE id = ?")) {

            preparedStatement.setInt(1, id);
            ResultSet resultSet = preparedStatement.executeQuery();

            if (resultSet.next()) {
                String name = resultSet.getString("name");
                double price = resultSet.getDouble("price");
                String description = resultSet.getString("description");
                String size = resultSet.getString("size");
                boolean syrup = resultSet.getBoolean("syrup");

                return new Beverages(name, price, description, size, syrup);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }

    public List<Beverages> getAllBeverages() {
        List<Beverages> beverages = new ArrayList<>();
        try (Connection connection = DBConfig.getDatabaseConnection();
             PreparedStatement preparedStatement = connection.prepareStatement(
                     "SELECT * FROM beverages")) {

            ResultSet resultSet = preparedStatement.executeQuery();

            while (resultSet.next()) {
                String name = resultSet.getString("name");
                double price = resultSet.getDouble("price");
                String description = resultSet.getString("description");
                String size = resultSet.getString("size");
                boolean syrup = resultSet.getBoolean("syrup");

                beverages.add(new Beverages(name, price, description, size, syrup));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return beverages;
    }

    public void updateBeverage(Beverages beverage, int id) {
        try (Connection connection = DBConfig.getDatabaseConnection();
             PreparedStatement preparedStatement = connection.prepareStatement(
                     "UPDATE beverages SET name = ?, price = ?, description = ?, size = ?, syrup = ? WHERE id = ?")) {

            preparedStatement.setString(1, beverage.getName());
            preparedStatement.setDouble(2, beverage.getPrice());
            preparedStatement.setString(3, beverage.getDescription());
            preparedStatement.setString(4, beverage.getMeasure());
            preparedStatement.setBoolean(5, beverage.hasSyrup());
            preparedStatement.setInt(6, id);

            preparedStatement.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void deleteBeverage(int id) {
        try (Connection connection = DBConfig.getDatabaseConnection();
             PreparedStatement preparedStatement = connection.prepareStatement(
                     "DELETE FROM beverages WHERE id = ?")) {

            preparedStatement.setInt(1, id);
            preparedStatement.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
