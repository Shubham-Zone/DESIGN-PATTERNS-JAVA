public class MiniDuckSimulator {

    public static void main(String[] args) {
        MallardDuck mallardDuck = new MallardDuck();
        mallardDuck.performFly();
        mallardDuck.performQuack();

        Duck model = new ModelDuck();
        model.performFly();

        // Changing the behavior dynamically
        model.setFlyBehavior(new FlyRocketPowered());
        model.performFly();
    }
}
