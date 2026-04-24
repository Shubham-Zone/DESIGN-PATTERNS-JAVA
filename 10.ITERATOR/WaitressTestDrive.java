public class WaitressTestDrive {
    public static void main(String[] args) {
        
        PancakeHouseMenu pancakeHouseMenu = new PancakeHouseMenu();
        DinnerMenu dinnerMenu = new DinnerMenu();

        /* 
        WaitressWithoutIterator waitressWithoutIterator 
        = new WaitressWithoutIterator(pancakeHouseMenu, dinnerMenu);

        waitressWithoutIterator.printMenu();
        */

        WaitressWithIterator waitressWithIterator 
        = new WaitressWithIterator(pancakeHouseMenu, dinnerMenu);
       
        waitressWithIterator.printMenu();
    }
}
