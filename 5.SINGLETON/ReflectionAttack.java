import java.lang.reflect.Constructor;

public class ReflectionAttack {
    public static void main(String[] args) throws Exception {

        // 1. Break normal singleton
        Constructor<SingletonWithSynchronized> c =
                SingletonWithSynchronized.class.getDeclaredConstructor();

        c.setAccessible(true);

        SingletonWithSynchronized obj1 =
                SingletonWithSynchronized.getInstance();
        SingletonWithSynchronized obj2 =
                c.newInstance();

        System.out.println("Normal singleton broken: " + (obj1 == obj2));

        // 2. Try breaking enum singleton
        try {
            Constructor<?>[] ctors =
                    EnumSingleton.class.getDeclaredConstructors();

            ctors[0].setAccessible(true);
            ctors[0].newInstance();   // JVM blocks this
        } catch (Exception e) {
            System.out.println("Enum singleton safe: " + e);
        }
    }
}
