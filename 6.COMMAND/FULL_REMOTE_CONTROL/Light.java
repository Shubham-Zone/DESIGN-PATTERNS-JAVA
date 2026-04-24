package FULL_REMOTE_CONTROL;

public abstract class Light {
    private String name;

    public Light(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public abstract void on();
    public abstract void off();
}
