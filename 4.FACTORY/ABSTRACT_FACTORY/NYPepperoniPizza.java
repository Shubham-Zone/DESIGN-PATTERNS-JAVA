package ABSTRACT_FACTORY;

public class NYPepperoniPizza extends Pizza {

    PizzaIngredientsFactory ingredientsFactory;

    public NYPepperoniPizza(PizzaIngredientsFactory ingredientsFactory) {
        this.ingredientsFactory = ingredientsFactory;
    }

    @Override
    public void prepare() {
        dough = ingredientsFactory.createDough();
        sauce = ingredientsFactory.createSauce();
    }

    @Override
    public void bake() {
        System.out.println("Baking NY style pepperoni pizza");
    }
    
}
