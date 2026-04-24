package FULL_REMOTE_CONTROL;

public class KitchenLight extends Light {

    public KitchenLight(String name) {
        super(name);
    }

    public void on() {
        System.out.println("Kitchen light is on");
    }

    public void off() {
        System.out.println("Kitchen light is off");
    }
    
}
