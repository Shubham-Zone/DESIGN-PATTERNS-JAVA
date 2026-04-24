package ABSTRACT_FACTORY;

public abstract class Pizza {
    String name;
    
    Dough dough;
    Sauce sauce;

    abstract void prepare();

    void bake() {
        System.out.println("Bake for 25 minutes at 350");
    }
 
    void cut() {
        System.out.println("Cutting the pizza into diagonal slices");
    }

    void box() {
        System.out.println("Boxing the pizza");
    }

    public String getName() {
        return name;
    }
}
