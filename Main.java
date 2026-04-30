import java.util.*;

public class Main {
    public static void main(String[] args) {
        InventoryManager manager = InventoryManager.getInstance();

        manager.addProduct(new NewProduct("Laptop"));
        manager.addProduct(new NewProduct("Smartphone"));

        LegacyItem oldItem1 = new LegacyItem(101, "Old Keyboard");
        LegacyItem oldItem2 = new LegacyItem(102, "Old Mouse");

        manager.addProduct(new ProductAdapter(oldItem1));
        manager.addProduct(new ProductAdapter(oldItem2));

        Iterator<Product> iterator = manager.returnInventory();

        while (iterator.hasNext()) {
            Product p = iterator.next();
            p.displayDetails();
        }
    }
}