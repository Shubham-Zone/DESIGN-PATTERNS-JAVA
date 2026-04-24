package ABSTRACT_FACTORY;

public class ChicagoPepperoniPizza extends Pizza {

    PizzaIngredientsFactory ingredientsFactory;

    public ChicagoPepperoniPizza(PizzaIngredientsFactory ingredientsFactory) {
        this.ingredientsFactory = ingredientsFactory;
    }

    @Override
    public void prepare() {
        System.out.println("Preparing " + name);
        dough = ingredientsFactory.createDough();
        sauce = ingredientsFactory.createSauce();
    }

    @Override
    public void bake() {
        System.out.println("Baking Chicago style pepperoni pizza");
    }
    
}
