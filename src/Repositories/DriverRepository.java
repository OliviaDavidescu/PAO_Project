package Repositories;

import Users.Driver;
import Config.DBConfig;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class DriverRepository {
    public void createDriver(Driver driver) {
        try (Connection connection = DBConfig.getDatabaseConnection();
             PreparedStatement preparedStatement = connection.prepareStatement(
                     "INSERT INTO drivers (first_name, last_name, phone_number, car_number) VALUES (?, ?, ?, ?)")) {

            preparedStatement.setString(1, driver.getFirstName());
            preparedStatement.setString(2, driver.getLastName());
            preparedStatement.setString(3, driver.getPhoneNumber());
            preparedStatement.setString(4, driver.getCarNumber());

            preparedStatement.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public Driver getDriverById(int id) {
        try (Connection connection = DBConfig.getDatabaseConnection();
             PreparedStatement preparedStatement = connection.prepareStatement(
                     "SELECT * FROM drivers WHERE id = ?")) {

            preparedStatement.setInt(1, id);
            ResultSet resultSet = preparedStatement.executeQuery();

            if (resultSet.next()) {
                String firstName = resultSet.getString("first_name");
                String lastName = resultSet.getString("last_name");
                String phoneNumber = resultSet.getString("phone_number");
                String carNumber = resultSet.getString("car_number");

                return new Driver(firstName, lastName, phoneNumber, carNumber);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }

    public List<Driver> getAllDrivers() {
        List<Driver> drivers = new ArrayList<>();
        try (Connection connection = DBConfig.getDatabaseConnection();
             PreparedStatement preparedStatement = connection.prepareStatement(
                     "SELECT * FROM drivers")) {

            ResultSet resultSet = preparedStatement.executeQuery();

            while (resultSet.next()) {
                String firstName = resultSet.getString("first_name");
                String lastName = resultSet.getString("last_name");
                String phoneNumber = resultSet.getString("phone_number");
                String carNumber = resultSet.getString("car_number");

                drivers.add(new Driver(firstName, lastName, phoneNumber, carNumber));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return drivers;
    }

    public void updateDriver(Driver driver, int id) {
        try (Connection connection = DBConfig.getDatabaseConnection();
             PreparedStatement preparedStatement = connection.prepareStatement(
                     "UPDATE drivers SET first_name = ?, last_name = ?, phone_number = ?, car_number = ? WHERE id = ?")) {

            preparedStatement.setString(1, driver.getFirstName());
            preparedStatement.setString(2, driver.getLastName());
            preparedStatement.setString(3, driver.getPhoneNumber());
            preparedStatement.setString(4, driver.getCarNumber());
            preparedStatement.setInt(5, id);

            preparedStatement.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void deleteDriver(int id) {
        try (Connection connection = DBConfig.getDatabaseConnection();
             PreparedStatement preparedStatement = connection.prepareStatement(
                     "DELETE FROM drivers WHERE id = ?")) {

            preparedStatement.setInt(1, id);
            preparedStatement.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
