package FACTORY_METHOD;

public class ChicagoPepperoniPizza extends Pizza {

    @Override
    public void prepare() {
        System.out.println("Preparing Chicago style pepperoni pizza");
    }

    @Override
    public void bake() {
        System.out.println("Baking Chicago style pepperoni pizza");
    }
    
}
