package Products;

public class Dessert extends Product {
    private String servingSize;
    private boolean isVegetarian;

    public Dessert(String name, double price, String description, String servingSize, boolean isVegetarian) {
        super(name, price, description);
        this.servingSize = servingSize;
        this.isVegetarian = isVegetarian;
    }

    // Getter and setter for serving size
    public String getServingSize() {
        return servingSize;
    }

    public void setServingSize(String servingSize) {
        this.servingSize = servingSize;
    }

    // Getter and setter for vegetarian status
    public boolean isVegetarian() {
        return isVegetarian;
    }

    public void setVegetarian(boolean isVegetarian) {
        this.isVegetarian = isVegetarian;
    }

    @Override
    public String toString() {
        return getName() + " - " + getPrice() + "$" + "\n" + "(" + getDescription() + ")" + "\n" +
                "Size: " + servingSize + "\n" +
                "Is vegetarian: " + isVegetarian + "\n";
    }

}
