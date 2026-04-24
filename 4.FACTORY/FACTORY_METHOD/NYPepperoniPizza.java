package FACTORY_METHOD;

public class NYPepperoniPizza extends Pizza {

    @Override
    public void prepare() {
        System.out.println("Preparing NY style pepperoni pizza");
    }

    @Override
    public void bake() {
        System.out.println("Baking NY style pepperoni pizza");
    }
    
}
