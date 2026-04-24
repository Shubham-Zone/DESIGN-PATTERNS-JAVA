public class SingletonWithoutThreadSafety {
    private static SingletonWithoutThreadSafety uniqueInstance;

    private SingletonWithoutThreadSafety() {}

    public static SingletonWithoutThreadSafety getInstance() { // LAZY initialization
        if(uniqueInstance == null) {
            System.out.println("Instance created");
            uniqueInstance = new SingletonWithoutThreadSafety();
        }

        return uniqueInstance;
    }
}