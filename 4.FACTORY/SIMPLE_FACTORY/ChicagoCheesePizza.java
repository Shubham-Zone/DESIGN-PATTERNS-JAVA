package SIMPLE_FACTORY;

public class ChicagoCheesePizza implements Pizza {

    @Override
    public void prepare() {
        System.out.println("Preparing Chicago style cheese pizza");
    }

    @Override
    public void bake() {
        System.out.println("Baking Chicago style cheese pizza");
    }
    
}
