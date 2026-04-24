
import java.util.List;

public class WaitressWithoutIterator {
    PancakeHouseMenu pancakeHouseMenu;
    DinnerMenu dinnerMenu;

    public WaitressWithoutIterator(PancakeHouseMenu pancakeHouseMenu, DinnerMenu dinnerMenu) {
        this.pancakeHouseMenu = pancakeHouseMenu;
        this.dinnerMenu = dinnerMenu;
    }

    public void printMenu() {
        List<MenuItem> pancakMenuItems = pancakeHouseMenu.getMenuItems();
        MenuItem[] dinnerMenuItems = dinnerMenu.getMenuItems();

        for(int i = 0; i < pancakMenuItems.size(); i++) {
            MenuItem menuItem = pancakMenuItems.get(0);
            System.out.println(menuItem.getName() + " ");
            System.out.println(menuItem.getDesc() + " ");
            System.out.println(menuItem.getCost() + " ");
        }

        for(int i = 0; i < dinnerMenuItems.length; i++) {
            MenuItem menuItem = pancakMenuItems.get(0);
            System.out.println(menuItem.getName() + " ");
            System.out.println(menuItem.getDesc() + " ");
            System.out.println(menuItem.getCost() + " ");
        }
    }
}
