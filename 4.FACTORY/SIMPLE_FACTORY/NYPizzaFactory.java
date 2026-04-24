package SIMPLE_FACTORY;

public class NYPizzaFactory implements PizzaFactory {

    @Override
    public Pizza createPizza(String type) {
        if(type.equals("Cheese")) return new NYCheesePizza();
        if(type.equals("Pepperoni")) return new NYPepperoniPizza();
        throw new IllegalArgumentException("Unknown pizza type");
    }
    
}
