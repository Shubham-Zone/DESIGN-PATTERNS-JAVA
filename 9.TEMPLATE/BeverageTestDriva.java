public class BeverageTestDriva {
    public static void main(String[] args) {
        CaffeineBeverage tea = new Tea();
        CaffeineBeverage coffee = new Coffee();
        
        System.out.println("Preparing Tea...");
        tea.prepareRecipe();
        System.out.println("\n\nPreparing Coffee...");
        coffee.prepareRecipe();
    }
}
