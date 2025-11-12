package Products;

public class DailyMenu extends Product {
    private String firstCourse;
    private String mainCourse;

    public DailyMenu(String name, double price, String description, String firstCourse, String mainCourse) {
        super(name, price, description);
        this.firstCourse = firstCourse;
        this.mainCourse = mainCourse;
    }

    public String getFirstCourse() {
        return firstCourse;
    }

    public void setFirstCourse(String firstCourse) {
        this.firstCourse = firstCourse;
    }

    public String getMainCourse() {
        return mainCourse;
    }

    public void setMainCourse(String mainCourse) {
        this.mainCourse = mainCourse;
    }

    @Override
    public String toString() {
        return getName() + " - " + getPrice() + "$" + "\n" + "(" + getDescription() + ")" + "\n" + firstCourse + ", " + mainCourse + "\n";
    }
}
