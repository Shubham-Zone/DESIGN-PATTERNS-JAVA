package SIMPLE_FACTORY;

public class ChicagoPizzaFactory implements PizzaFactory {

    @Override
    public Pizza createPizza(String type) {
        if(type.equals("Cheese")) return new ChicagoCheesePizza();
        if(type.equals("Pepperoni")) return new ChicagoPepperoniPizza();
        throw new IllegalArgumentException("Unknown pizza type");
    }
    
}
