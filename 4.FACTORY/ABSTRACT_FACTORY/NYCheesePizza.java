package ABSTRACT_FACTORY;

public class NYCheesePizza extends Pizza {

    PizzaIngredientsFactory ingredientsFactory;

    public NYCheesePizza(PizzaIngredientsFactory ingredientsFactory) {
        name = "NY Style Sauce and Cheese Pizza";
        this.ingredientsFactory = ingredientsFactory;
    }

    void prepare() {
        dough = ingredientsFactory.createDough();
        sauce = ingredientsFactory.createSauce();
    }
}
