package ABSTRACT_FACTORY;

public class ChicagoCheesePizza extends Pizza {

    PizzaIngredientsFactory ingredientsFactory;

    public ChicagoCheesePizza(PizzaIngredientsFactory ingredientsFactory) {
        this.ingredientsFactory = ingredientsFactory;
    }

    void prepare() {
        System.out.println("Preparing " + name);
        dough = ingredientsFactory.createDough();
        sauce = ingredientsFactory.createSauce();
    }

    @Override
    void cut() {
        System.out.println("Cutting the pizza into square slices");
    }
}