package Service;

import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;
import Config.DBConfig;
import java.sql.*;
import Users.Client;
import Repositories.ClientRepository;
import com.sun.tools.javac.Main;

public class UserService {
    private Map<String, Client> clients;

    public UserService() {
        this.clients = new HashMap<>();
    }

    public void registerClient(Scanner scanner) {
        System.out.println("Client Registration:");

        System.out.print("Enter first name: ");
        String firstName = scanner.nextLine();

        System.out.print("Enter last name: ");
        String lastName = scanner.nextLine();

        System.out.print("Enter phone number: ");
        String phoneNumber = scanner.nextLine();

        System.out.print("Enter email: ");
        String email = scanner.nextLine();

        System.out.print("Enter password: ");
        String password = scanner.nextLine();

        Client client = new Client(firstName, lastName, phoneNumber, email, password);
        ClientRepository clientRepository = new ClientRepository();
        clientRepository.createClient(client);
        System.out.println("Client registration successful.");
    }

    public Client login(Scanner scanner) {
        System.out.println("Client Login:");

        System.out.print("Enter email: ");
        String enteredEmail = scanner.nextLine();

        System.out.print("Enter password: ");
        String enteredPassword = scanner.nextLine();

        try (Connection connection = DBConfig.getDatabaseConnection();
             PreparedStatement preparedStatement = connection.prepareStatement(
                     "SELECT * FROM clients WHERE email = ?")) {

            preparedStatement.setString(1, enteredEmail);
            ResultSet resultSet = preparedStatement.executeQuery();

            if (resultSet.next()) {
                String storedPassword = resultSet.getString("password");
                if (enteredPassword.equals(storedPassword)) {
                    String firstName = resultSet.getString("first_name");
                    String lastName = resultSet.getString("last_name");
                    String phoneNumber = resultSet.getString("phone_number");

                    System.out.println("Login successful. Welcome back, " + firstName + "!");
                    return new Client(firstName, lastName, phoneNumber, enteredEmail, storedPassword);
                } else {
                    System.out.println("Incorrect password. Please try again.");
                }
            } else {
                System.out.println("Client not found. Please register or try again.");
            }
        } catch (SQLException e) {
            e.printStackTrace();
            System.out.println("Error during login. Please try again.");
        }
        return null;
    }

    public void viewAccount(Client client){
        String email = client.getEmail();
        ClientRepository clientRepository = new ClientRepository();
        Client displayClient = clientRepository.getClientByEmail(email);
        System.out.println(displayClient);
    }

    public void updateAccount(Client client, Scanner scanner) {
        System.out.println("Enter new first name (or press enter to keep current): ");
        String firstName = scanner.nextLine();
        if (!firstName.isEmpty()) client.setFirstName(firstName);

        System.out.println("Enter new last name (or press enter to keep current): ");
        String lastName = scanner.nextLine();
        if (!lastName.isEmpty()) client.setLastName(lastName);

        System.out.println("Enter new phone number (or press enter to keep current): ");
        String phoneNumber = scanner.nextLine();
        if (!phoneNumber.isEmpty()) client.setPhoneNumber(phoneNumber);

        System.out.println("Enter new password (or press enter to keep current): ");
        String password = scanner.nextLine();
        if (!password.isEmpty()) client.setPassword(password);

        ClientRepository clientRepository = new ClientRepository();
        clientRepository.updateClient(client);
        System.out.println("Account updated successfully!");
    }

    public void deleteAccount(Client client) {
        ClientRepository clientRepository = new ClientRepository();
        clientRepository.deleteClientByEmail(client.getEmail());
        System.out.println("Account deleted successfully!");
    }

}
