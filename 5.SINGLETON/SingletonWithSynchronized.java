
import java.io.Serializable;

public class SingletonWithSynchronized implements Serializable {
    private static SingletonWithSynchronized uniqueInstance;

    private SingletonWithSynchronized() {}

    public static synchronized SingletonWithSynchronized getInstance() {
        if(uniqueInstance == null) {
            System.out.println("Instance created");
            uniqueInstance = new SingletonWithSynchronized();
        }
        System.out.println("Instance already created");

        return uniqueInstance;
    }
    
}
