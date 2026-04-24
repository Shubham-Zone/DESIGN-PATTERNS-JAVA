public class SingletonWithSynchronizedOptimised {
    private volatile static SingletonWithSynchronizedOptimised uniqueInstance;

    private SingletonWithSynchronizedOptimised() {}

    public static SingletonWithSynchronizedOptimised getInstance() {
        if(uniqueInstance == null) {
            synchronized (SingletonWithSynchronizedOptimised.class) {
                if(uniqueInstance == null) { // Double Checked locking
                    uniqueInstance = new SingletonWithSynchronizedOptimised();
                }
            }
        }

        return uniqueInstance;
    }
}
