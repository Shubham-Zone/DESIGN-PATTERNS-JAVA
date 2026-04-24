package ABSTRACT_FACTORY;

public class NYStylePizzaStore extends PizzaStore {

    PizzaIngredientsFactory ingredientsFactory = new NyPizzaIngredientsFactory();

    @Override
    public Pizza createPizza(String type) {
        if(type.equals("Cheese")) {
            return new NYCheesePizza(ingredientsFactory);
        } else if(type.equals("Pepperoni")) {
            return new NYPepperoniPizza(ingredientsFactory);
        }
        throw new IllegalArgumentException("Unknown pizza type");
    }
    
}
