package FACTORY_METHOD;

public class NYStylePizzaStore extends PizzaStore {

    @Override
    public Pizza createPizza(String type) {
        if(type.equals("Cheese")) {
            return new NYCheesePizza();
        } else if(type.equals("Pepperoni")) {
            return new NYPepperoniPizza();
        }
        throw new IllegalArgumentException("Unknown pizza type");
    }
    
}
