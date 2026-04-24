
import java.util.Iterator;

public class WaitressWithIterator {
    PancakeHouseMenu pancakeHouseMenu;
    DinnerMenu dinnerMenu;

    public WaitressWithIterator(PancakeHouseMenu pancakeHouseMenu, DinnerMenu dinnerMenu) {
        this.pancakeHouseMenu = pancakeHouseMenu;
        this.dinnerMenu = dinnerMenu;
    }

    public void printMenu() {
        Iterator pancakeMenuIterator = pancakeHouseMenu.createIterator();
        Iterator dinnerMenuIterator  = dinnerMenu.createIterator();

        System.out.println("MENU\n-----\nBREAKFAST");
        printMenu(pancakeMenuIterator);
        System.out.println("\nLUNCH");
        printMenu(dinnerMenuIterator);
    }

    public void printMenu(Iterator iterator) {
        while (iterator.hasNext()) {
            MenuItem menuItem = (MenuItem) iterator.next();
            System.out.println(menuItem.getName());
            System.out.println(menuItem.getDesc());
            System.out.println(menuItem.getCost());
        }
    }
}
