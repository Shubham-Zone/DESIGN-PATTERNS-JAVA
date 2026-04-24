package SIMPLE_FACTORY;

public class PizzaTestDrive {
    public static void main(String[] args) {
        System.out.println("Ordering from NY Pizza store");
        PizzaFactory factory = new NYPizzaFactory();
        PizzaStore pizzaStore = new PizzaStore(factory);
        pizzaStore.orderPizza("Pepperoni");

        System.out.println("Ordering from Chicago Pizza store");
        factory = new ChicagoPizzaFactory();
        pizzaStore = new PizzaStore(factory);
        pizzaStore.orderPizza("Cheese");
    }
}
