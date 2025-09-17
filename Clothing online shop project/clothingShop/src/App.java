// ClothingShop.java
import java.util.Scanner;

public class App {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        clothingShopMethods shop = new clothingShopMethods();

        while (true) {
            System.out.println("\n--- Clothing Online Shop ---");
            System.out.println("1. Add Cloth");
            System.out.println("2. Show All Clothes");
            System.out.println("3. Sort Clothes by Price");
            System.out.println("4. Search Cloth by Name");
            System.out.println("5. Update Cloth");
            System.out.println("6. Delete Cloth");
            System.out.println("7. Exit");

            int choice = inputErrorHandler.readInt(scanner, "Choose an option: ");

            switch (choice) {
                case 1: shop.addCloth(scanner); break;
                case 2: shop.showClothes(); break;
                case 3: shop.sortByPrice(); break;
                case 4: shop.searchCloth(scanner); break;
                case 5: shop.updateCloth(scanner); break;
                case 6: shop.deleteCloth(scanner); break;
                case 7: System.out.println("Exiting..."); return;
                default: System.out.println("Invalid choice. Try again.");
            }
        }
    }
}
