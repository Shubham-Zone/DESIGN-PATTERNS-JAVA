
import java.util.Iterator;

public class DinnerMenuIterator implements Iterator {
    MenuItem[] menuItems;
    int position;

    public DinnerMenuIterator(MenuItem[] menuItems, int position) {
        this.menuItems = menuItems;
        this.position = position;
    }

    @Override
    public boolean hasNext() {
        if(position >= menuItems.length || menuItems[position] == null) {
            return false;
        }

        return true;
    }

    @Override
    public Object next() {
        MenuItem menuItem = menuItems[position];
        position++;
        return (Object) menuItem;
    }
    
}
