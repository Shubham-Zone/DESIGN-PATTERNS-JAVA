package SIMPLE_FACTORY;

public class NYCheesePizza implements Pizza {

    @Override
    public void prepare() {
        System.out.println("Preparing NY style cheese pizza");
    }

    @Override
    public void bake() {
        System.out.println("Baking NY style cheese pizza");
    }
}
