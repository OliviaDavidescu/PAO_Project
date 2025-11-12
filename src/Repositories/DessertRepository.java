package Repositories;

import Products.Dessert;
import Config.DBConfig;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class DessertRepository {
    public void createDessert(Dessert dessert) {
        try (Connection connection = DBConfig.getDatabaseConnection();
             PreparedStatement preparedStatement = connection.prepareStatement(
                     "INSERT INTO products (name, price, description, type, serving_size, is_vegetarian) " +
                             "VALUES (?, ?, ?, ?, ?, ?)")) {

            preparedStatement.setString(1, dessert.getName());
            preparedStatement.setDouble(2, dessert.getPrice());
            preparedStatement.setString(3, dessert.getDescription());
            preparedStatement.setString(4, "Dessert");
            preparedStatement.setString(5, dessert.getServingSize());
            preparedStatement.setBoolean(6, dessert.isVegetarian());

            preparedStatement.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public Dessert getDessertById(int id) {
        try (Connection connection = DBConfig.getDatabaseConnection();
             PreparedStatement preparedStatement = connection.prepareStatement(
                     "SELECT * FROM desserts WHERE id = ?")) {

            preparedStatement.setInt(1, id);
            ResultSet resultSet = preparedStatement.executeQuery();

            if (resultSet.next()) {
                String name = resultSet.getString("name");
                double price = resultSet.getDouble("price");
                String description = resultSet.getString("description");
                String servingSize = resultSet.getString("serving_size");
                boolean isVegetarian = resultSet.getBoolean("is_vegetarian");

                return new Dessert(name, price, description, servingSize, isVegetarian);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }

    public List<Dessert> getAllDesserts() {
        List<Dessert> desserts = new ArrayList<>();
        try (Connection connection = DBConfig.getDatabaseConnection();
             PreparedStatement preparedStatement = connection.prepareStatement(
                     "SELECT * FROM desserts")) {

            ResultSet resultSet = preparedStatement.executeQuery();

            while (resultSet.next()) {
                String name = resultSet.getString("name");
                double price = resultSet.getDouble("price");
                String description = resultSet.getString("description");
                String servingSize = resultSet.getString("serving_size");
                boolean isVegetarian = resultSet.getBoolean("is_vegetarian");

                desserts.add(new Dessert(name, price, description, servingSize, isVegetarian));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return desserts;
    }

    public void updateDessert(Dessert dessert, int id) {
        try (Connection connection = DBConfig.getDatabaseConnection();
             PreparedStatement preparedStatement = connection.prepareStatement(
                     "UPDATE desserts SET name = ?, price = ?, description = ?, serving_size = ?, is_vegetarian = ? WHERE id = ?")) {

            preparedStatement.setString(1, dessert.getName());
            preparedStatement.setDouble(2, dessert.getPrice());
            preparedStatement.setString(3, dessert.getDescription());
            preparedStatement.setString(4, dessert.getServingSize());
            preparedStatement.setBoolean(5, dessert.isVegetarian());
            preparedStatement.setInt(6, id);

            preparedStatement.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void deleteDessert(int id) {
        try (Connection connection = DBConfig.getDatabaseConnection();
             PreparedStatement preparedStatement = connection.prepareStatement(
                     "DELETE FROM desserts WHERE id = ?")) {

            preparedStatement.setInt(1, id);
            preparedStatement.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
