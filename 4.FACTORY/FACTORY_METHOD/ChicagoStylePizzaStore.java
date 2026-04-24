package FACTORY_METHOD;

public class ChicagoStylePizzaStore extends PizzaStore {

    @Override
    public Pizza createPizza(String type) {
        if(type.equals("Cheese")) {
            return new ChicagoCheesePizza();
        } else if(type.equals("Pepperoni")) {
            return new ChicagoPepperoniPizza();
        }

        throw new IllegalArgumentException("Unknown pizza type");
    }
    
}
