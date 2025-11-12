package Products;

public class Beverages extends Product {
    private String size;
    private boolean syrup;

    public Beverages(String name, double price, String description, String size, boolean syrup) {
        super(name, price, description);
        this.size = size;
        this.syrup = syrup;
    }

    public String getMeasure() {
        return size;
    }

    public void setMeasure(String measure) {
        this.size = measure;
    }

    public boolean hasSyrup() {
        return syrup;
    }

    public void setSyrup(boolean syrup) {
        this.syrup = syrup;
    }

    @Override
    public String toString() {
        return getName() + " - " + getPrice() + "$" + "\n" + "(" + getDescription() + ")" + "\n" +
                "Size: '" + size + "\n" +
                "Syrup: " + syrup + "\n";
    }

}
