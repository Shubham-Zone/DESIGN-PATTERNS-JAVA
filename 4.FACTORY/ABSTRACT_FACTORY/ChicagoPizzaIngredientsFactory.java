package ABSTRACT_FACTORY;

public class ChicagoPizzaIngredientsFactory implements PizzaIngredientsFactory {

    @Override
    public Dough createDough() {
        return new ChicagoStyleDough();
    }

    @Override
    public Sauce createSauce() {
        return new ChicagoStyleSauce();
    }
    
}
