package Menu;

import java.util.ArrayList;
import java.util.List;
import Products.*;

public class Menu {
    private int id;
    private String name;
    private int restaurantId;
    private List<Product> products;

    public Menu(String name, int restaurantId) {
        this.name = name;
        this.restaurantId = restaurantId;
        this.products = new ArrayList<>();
    }

    public Menu(int id, String name) {
        this.id = id;
        this.name = name;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    // Name
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    // RestaurantId
    public int getRestaurantId() {
        return restaurantId;
    }

    public void setRestaurantId(int restaurantId) {
        this.restaurantId = restaurantId;
    }

    // Products
    public List<Product> getProducts() {
        return products;
    }

    public void setProducts(List<Product> products) {
        this.products = products;
    }

    public void addProduct(Product product) {
        products.add(product);
    }

}
