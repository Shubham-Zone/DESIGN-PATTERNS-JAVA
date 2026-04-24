import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class PancakeHouseMenu implements Menu {
    List<MenuItem> menuItems;

    public PancakeHouseMenu() {
        menuItems = new ArrayList<MenuItem>();

        menuItems.add(new MenuItem("K&B's pancake Breakfast", 
            "Pancake with toast",
            true,
            2.99
        ));

        menuItems.add(new MenuItem("Regular pancake Breakfast", 
            "Pancake withn sausage",
            true,
            1.99
        ));

        menuItems.add(new MenuItem("Blueberry pancake Breakfast", 
            "Pancake with blueberry",
            true,
            3.99
        ));

        menuItems.add(new MenuItem("Waffles", 
            "Waffles with your choice of blueberries or strawberries",
            true,
            5.99
        ));
    }

    public List<MenuItem> getMenuItems() {
        return menuItems;
    }

    @Override
    public Iterator createIterator() {
        return menuItems.iterator();
    }
}
