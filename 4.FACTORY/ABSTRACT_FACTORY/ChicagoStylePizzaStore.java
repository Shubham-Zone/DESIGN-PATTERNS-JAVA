package ABSTRACT_FACTORY;

public class ChicagoStylePizzaStore extends PizzaStore {

    PizzaIngredientsFactory ingredientsFactory = new ChicagoPizzaIngredientsFactory();

    @Override
    public Pizza createPizza(String type) {
        if(type.equals("Cheese")) {
            return new ChicagoCheesePizza(ingredientsFactory);
        } else if(type.equals("Pepperoni")) {
            return new ChicagoPepperoniPizza(ingredientsFactory);
        }

        throw new IllegalArgumentException("Unknown pizza type");
    }
    
}
