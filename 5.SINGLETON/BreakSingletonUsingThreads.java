public class BreakSingletonUsingThreads {
    public static void main(String[] args) {
        /* -- Breaking simple Singleton
        Thread t1 = new Thread(() -> SingletonWithoutThreadSafety.getInstance());
        Thread t2 = new Thread(() -> SingletonWithoutThreadSafety.getInstance());
        t1.start();
        t2.start();
        */

        /* -- Breaking synchronized block (Not breakable using threads) */
        Thread t1 = new Thread(() -> SingletonWithSynchronized.getInstance());
        Thread t2 = new Thread(() -> SingletonWithSynchronized.getInstance());
        t1.start();
        t2.start();
    }
}
