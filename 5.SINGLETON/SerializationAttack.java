import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;

public class SerializationAttack {

    public static void main(String[] args) {
        try {
            SingletonWithSynchronized s1 = SingletonWithSynchronized.getInstance();

            // serialize
            ObjectOutputStream out = new ObjectOutputStream(new FileOutputStream("x"));

            out.writeObject(s1);

            // deserialize
            ObjectInputStream in = new ObjectInputStream(new FileInputStream("x"));
            SingletonWithSynchronized s2 = (SingletonWithSynchronized) in.readObject();

            System.out.println(s1 == s2);
        } catch (Exception e) {
            System.out.println("Something breaks: " + e.getMessage());
        }

    }
}
