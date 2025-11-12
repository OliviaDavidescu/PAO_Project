package Repositories;

import Users.Client;
import Config.DBConfig;
import java.sql.*;

public class ClientRepository {
    public void createClient(Client client) {
        try (Connection connection = DBConfig.getDatabaseConnection();
             PreparedStatement preparedStatement = connection.prepareStatement(
                     "INSERT INTO clients (first_name, last_name, phone_number, email, password) VALUES (?, ?, ?, ?, ?)")) {

            preparedStatement.setString(1, client.getFirstName());
            preparedStatement.setString(2, client.getLastName());
            preparedStatement.setString(3, client.getPhoneNumber());
            preparedStatement.setString(4, client.getEmail());
            preparedStatement.setString(5, client.getPassword());

            preparedStatement.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public Client getClientByEmail(String email) {
        try (Connection connection = DBConfig.getDatabaseConnection();
             PreparedStatement preparedStatement = connection.prepareStatement(
                     "SELECT * FROM clients WHERE email = ?")) {

            preparedStatement.setString(1, email);
            ResultSet resultSet = preparedStatement.executeQuery();

            if (resultSet.next()) {
                String firstName = resultSet.getString("first_name");
                String lastName = resultSet.getString("last_name");
                String phoneNumber = resultSet.getString("phone_number");
                String password = resultSet.getString("password");

                return new Client(firstName, lastName, phoneNumber, email, password);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null; // Client not found
    }

    public void updateClient(Client client) {
        try (Connection connection = DBConfig.getDatabaseConnection();
             PreparedStatement preparedStatement = connection.prepareStatement(
                     "UPDATE clients SET first_name = ?, last_name = ?, phone_number = ?, password = ? WHERE email = ?")) {

            preparedStatement.setString(1, client.getFirstName());
            preparedStatement.setString(2, client.getLastName());
            preparedStatement.setString(3, client.getPhoneNumber());
            preparedStatement.setString(4, client.getPassword());
            preparedStatement.setString(5, client.getEmail());

            preparedStatement.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void deleteClientByEmail(String email) {
        try (Connection connection = DBConfig.getDatabaseConnection();
             PreparedStatement preparedStatement = connection.prepareStatement(
                     "DELETE FROM clients WHERE email = ?")) {

            preparedStatement.setString(1, email);
            preparedStatement.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }


}
