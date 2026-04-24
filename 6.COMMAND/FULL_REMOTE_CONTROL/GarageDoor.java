package FULL_REMOTE_CONTROL;

public class GarageDoor {
    String name;

    public GarageDoor(String name) {
        this.name = name;
    }

    public void open() {
        System.out.println("Garage door is open");
    }

    public void close() {
        System.out.println("Garage door is close");
    }
}
