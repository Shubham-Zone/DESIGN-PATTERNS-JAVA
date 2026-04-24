package ABSTRACT_FACTORY;

public class PizzaTestDrive {

    public static void main(String[] args) {
        PizzaStore pizzaStore = new NYStylePizzaStore();
        Pizza pizza = pizzaStore.orderPizza("Cheese");
        System.out.print("Ethan ordered a " + pizza.getName() + "\n");
        
        pizzaStore = new ChicagoStylePizzaStore();
        pizza = pizzaStore.orderPizza("Cheese");
        System.out.print("Joel ordered a " + pizza.getName() + "\n");
        PizzaStore pizzaStore1 = new NYStylePizzaStore();
        Pizza pizza2 = pizzaStore1.createPizza("Cheese");
        System.out.println("I am bypassing all steps and getting the pizza directly with name: " + pizza2.getName());
    }
}
