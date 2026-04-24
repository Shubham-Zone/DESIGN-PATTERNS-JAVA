public class SingletonEagerlyCreated {
    private static SingletonEagerlyCreated uniqueInstance = new SingletonEagerlyCreated();

    private SingletonEagerlyCreated() {}

    public static SingletonEagerlyCreated getInstance() {
        return uniqueInstance;
    }
    
}
