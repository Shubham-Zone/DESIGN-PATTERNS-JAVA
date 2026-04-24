package FULL_REMOTE_CONTROL;

public class LivingRoomLight extends Light {

    public LivingRoomLight(String name) {
        super(name);
    }

    @Override
    public void on() {
        System.out.println("Living room light is on");
    }

    @Override
    public void off() {
        System.out.println("Living room light is off");
    }
    
}
