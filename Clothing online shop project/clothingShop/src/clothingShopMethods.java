// ClothingShopMethods.java
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Scanner;

public class clothingShopMethods {
    private ArrayList<cloth> clothes = new ArrayList<>();

    public void addCloth(Scanner scanner) {
        String name = inputErrorHandler.readString(scanner, "Enter cloth name: ");
        double price = inputErrorHandler.readDouble(scanner, "Enter price: ");
        clothes.add(new cloth(name, price));
        System.out.println("Cloth added.");
    }

    public void showClothes() {
        if (clothes.isEmpty()) {
            System.out.println("No clothes available.");
            return;
        }
        for (cloth cloth : clothes) {
            System.out.println(cloth);
        }
    }

    public void sortByPrice() {
        Collections.sort(clothes, Comparator.comparingDouble(c -> c.price));
        System.out.println("Clothes sorted by price.");
        showClothes();
    }

    public void searchCloth(Scanner scanner) {
        String key = inputErrorHandler.readString(scanner, "Enter cloth name to search: ");
        sortByName();
        int index = binarySearch(key);
        if (index != -1) {
            System.out.println("Found: " + clothes.get(index));
        } else {
            System.out.println("Cloth not found.");
        }
    }

    private int binarySearch(String key) {
        // Create a new array of cloth names
        String[] names = new String[clothes.size()];
        for (int i = 0; i < clothes.size(); i++) {
            names[i] = clothes.get(i).name;
        }

        // Use the updated binarySearch class
        return binarySearch.safeSearch(names, key);
    }   

    private void sortByName() {
        Collections.sort(clothes, Comparator.comparing(c -> c.name));
    }


    public void updateCloth(Scanner scanner) {
        String name = inputErrorHandler.readString(scanner, "Enter cloth name to update: ");
        int index = binarySearch(name);
        if (index != -1) {
            String newName = inputErrorHandler.readString(scanner, "Enter new name: ");
            double newPrice = inputErrorHandler.readDouble(scanner, "Enter new price: ");
            clothes.set(index, new cloth(newName, newPrice));
            System.out.println("Cloth updated.");
        } else {
            System.out.println("Cloth not found.");
        }
    }

    public void deleteCloth(Scanner scanner) {
        String name = inputErrorHandler.readString(scanner, "Enter cloth name to delete: ");
        int index = binarySearch(name);
        if (index != -1) {
            clothes.remove(index);
            System.out.println("Cloth deleted.");
        } else {
            System.out.println("Cloth not found.");
        }
    }
}
