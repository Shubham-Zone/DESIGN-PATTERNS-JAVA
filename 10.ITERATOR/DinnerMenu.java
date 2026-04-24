
import java.util.Iterator;


public class DinnerMenu implements Menu {

    static final int MAX_ITEMS = 6;
    MenuItem[] menuItems;

    public DinnerMenu() {
        menuItems = new MenuItem[MAX_ITEMS];

        menuItems[0] = new MenuItem("Veg BLT", "Fakin' Bacon with lettuce & tomato on whole wheat", true, 2.99);
        menuItems[1] = new MenuItem("BLT", "Bacon with lettuce & tomato on whole wheat", false, 2.99);
        menuItems[2] = new MenuItem("Soup of the Day", "Soup of the day with a side of potato salad", false, 3.29);
        menuItems[3] = new MenuItem("Hotdog", "A hot dog with sauerkraut, relish, onions, topped with cheese", false, 3.05);
        menuItems[4] = new MenuItem("Pasta", "Spaghetti with marinara sauce and a slice of sourdough bread", true, 3.89);
        menuItems[5] = new MenuItem("Garden Salad", "Fresh garden vegetables with house dressing", true, 2.49);
    }

    public MenuItem[] getMenuItems() {
        return menuItems;
    }

    @Override
    public Iterator createIterator() {
        return new DinnerMenuIterator(menuItems, 0);
    }

}

