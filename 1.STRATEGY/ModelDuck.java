public class ModelDuck extends Duck {

    public ModelDuck() {
        flyBehavior = new FlyWithNoWay();
        quackBehavior = new Quack();
    }

    @Override
    public void display() {
        System.out.println("I'm model duck");
    }
    
}
