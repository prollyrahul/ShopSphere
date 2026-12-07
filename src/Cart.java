import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;

public class Cart {
    private  Inventory inventory;
    private Map<Integer, Integer> items = new LinkedHashMap<>();

    public Cart(Inventory inventory){
        this.inventory = inventory;
    }

    public void addItem(int productId, int quantity){

        Product product = inventory.findById(productId);

        if(product == null){
            throw new IllegalArgumentException("Product ID Does Not Exist.");
        }

        if(quantity <= 0){
            throw new IllegalArgumentException("Quantity Must be Positive.");
        }

        items.merge(productId, quantity, Integer::sum);

    }

    public void removeItem(int productId){

        if(!items.containsKey(productId)){

            throw new IllegalArgumentException("The Provided Product ID is Not in Your Cart.");
        }
        items.remove(productId);
    }

    public Map<Integer, Integer> getItems(){
        return Collections.unmodifiableMap(items);
    }

    public  void clearCart(){
        items.clear();
    }

    public void updateQuantity(int productId, int quantity){

        if(quantity <= 0){
            throw new IllegalArgumentException("Quantity Must be Positive.");
        }

        if(!items.containsKey(productId)){
            throw new IllegalArgumentException("The Provided Product ID is Not in Your Cart.");
        }

        items.put(productId, quantity);
    }

    public void displayCart(){
        if(items.isEmpty()){
            System.out.println("Your Cart is Empty");
            return;
        }

        System.out.println("\n========================= Your Cart =========================");
        System.out.printf("%-10s %-20s %-10s %-12s %-12s%n",
            "ID", "NAME", "QUANTITY", "PRICE", "SUBTOTAL"
        );

        System.out.println("----------------------------------------------------------------");

        double total = 0;

        for(Map.Entry<Integer, Integer> entry : items.entrySet()){

            int productId = entry.getKey();
            int quantity = entry.getValue();

            Product product = inventory.findById(productId);

            String name = product.getName();
            double price = product.getPrice();

            double subtotal = price*quantity;

            System.out.printf("%-10d %-20s %-10d %-12.2f %-12.2f%n",
                productId, name, quantity, price, subtotal
            );

            total += subtotal;
        }
        System.out.println("---------------------------------------------------------------");
        System.out.printf("Grand Total: %.2f%n", total);
    }
}
