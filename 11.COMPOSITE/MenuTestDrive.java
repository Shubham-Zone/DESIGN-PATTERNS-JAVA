public class MenuTestDrive {
    public static void main(String[] args) {
        MenuComponent pancakeHouseMenu =
            new Menu("PANCAKE HOUSE MENU", "Breakfast");

        MenuComponent dinnerMenu =
            new Menu("DINNER MENU", "Lunch");
        
        MenuComponent cafeMenu =
            new Menu("CAFE MENU", "Dinner");
        
        MenuComponent dessertMenu =
            new Menu("DESSERT MENU", "Dessert of course!");
        
        MenuComponent allMenus =
            new Menu("ALL MENUS", "All menus combined");
        
        allMenus.add(pancakeHouseMenu);
        allMenus.add(dinnerMenu);
        allMenus.add(cafeMenu);
        
        // Adding menu items
        dinnerMenu.add(new MenuItem("Pasta", "White sause pasta",
         true, 1.59));

        dinnerMenu.add(dessertMenu);

        dessertMenu.add(new MenuItem("Apple pie",
         "Apple pie with a flakey crust", true, 2.27));
        
        Waitress waitress = new Waitress(allMenus);
        waitress.print();
    }
}
