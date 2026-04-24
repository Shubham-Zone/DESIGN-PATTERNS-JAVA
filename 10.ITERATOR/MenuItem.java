public class MenuItem {
    private String name;
    private String desc;
    private boolean  isVegetarian;
    private double cost;

    public MenuItem(String name, String desc, boolean  isVegeratian, double cost) {
        this.name = name;
        this.desc = desc;
        this.isVegetarian = isVegeratian;;
        this.cost = cost;
    }

    public String getName() {
        return name;
    }

    public String getDesc() {
        return desc;
    }

    public Boolean getIsVegetarian() {
        return isVegetarian;
    }

    public double getCost() {
        return cost;
    }
}
