package SIMPLE_FACTORY;

public class NYPepperoniPizza implements Pizza {

    @Override
    public void prepare() {
        System.out.println("Preparing NY style pepperoni pizza");
    }

    @Override
    public void bake() {
        System.out.println("Baking NY style pepperoni pizza");
    }
    
}
