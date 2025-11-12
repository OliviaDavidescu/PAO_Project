package Service;

import Products.Product;
import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class OrderService {
    private Scanner scanner;
    private Map<String, Integer> currentOrder;
    private Product[] products;

    public OrderService(Product[] products) {
        this.scanner = new Scanner(System.in);
        this.currentOrder = new HashMap<>();
        this.products = products;
    }

    public void placeOrder() {
        selectItems();
        confirmOrder();
        AuditService.logAction("placeOrder");
    }

    private void selectItems() {
        double totalPrice = 0.0;

        // Prompt the user to enter the name of the product and its quantity
        System.out.println("Enter the name of the product you want to order. Enter 'done' to finish order.");
        while (true) {
            System.out.print("Product name: ");
            String productName = scanner.nextLine();
            if (productName.equalsIgnoreCase("done")) {
                break;
            }

            Product product = getProductByName(productName);
            if (product == null) {
                System.out.println("Product not found.");
                continue;
            }

            System.out.print("Quantity: ");
            int quantity = scanner.nextInt();
            scanner.nextLine();
            if (quantity <= 0) {
                System.out.println("Quantity must be greater than 0.");
                continue;
            }

            double productPrice = product.getPrice() * quantity;
            System.out.println(productName + " - Quantity: " + quantity + ", Price: $" + productPrice);

            totalPrice += productPrice;

            currentOrder.put(productName, currentOrder.getOrDefault(productName, 0) + quantity);
        }

        System.out.println("Total Price: $" + totalPrice);
        AuditService.logAction("selectItems");
    }

    private void confirmOrder() {
        System.out.println("Your order:");
        for (Map.Entry<String, Integer> entry : currentOrder.entrySet()) {
            String productName = entry.getKey();
            int quantity = entry.getValue();
            System.out.println(productName + " - Quantity: " + quantity);
        }
        AuditService.logAction("confirmOrder");
    }

    private Product getProductByName(String productName) {
        for (Product product : products) {
            if (product.getName().equalsIgnoreCase(productName)) {
                return product;
            }
        }
        return null;
    }
}
