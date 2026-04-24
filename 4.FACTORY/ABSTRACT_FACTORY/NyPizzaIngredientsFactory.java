package ABSTRACT_FACTORY;

public class NyPizzaIngredientsFactory implements PizzaIngredientsFactory {

    @Override
    public Dough createDough() {
        return new NYStyleDough();
    }

    @Override
    public Sauce createSauce() {
        return new NYStyleSauce();
    }
    
}
