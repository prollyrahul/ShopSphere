import java.util.List;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Map;

public class OrderService{

    private Inventory inventory;
    private List<Order> orders = new ArrayList<>();
    private int nextOrderId = 1;

    public OrderService(Inventory inventory){
        this.inventory = inventory;
    }

    public Order placeOrder(Map<Integer, Integer> productQuantities){


        if(productQuantities == null || productQuantities.isEmpty()){
            throw new IllegalArgumentException("Order cannot be empty.");
        }

        List<OrderItem> orderItems = new ArrayList<>();

        for(Map.Entry<Integer, Integer> entry : productQuantities.entrySet()){

            int productId = entry.getKey();
            int totalQuantity = entry.getValue();

            if(totalQuantity <= 0){
                throw new IllegalArgumentException("Order quantity must be positive.");
            }

            Product product = inventory.findById(productId);

            if(product == null){
                throw new IllegalArgumentException("Invalid Product ID: " + productId);
            }
            if(product.getStockQuantity() < totalQuantity){
                throw new IllegalArgumentException("Insufficient stock for Product ID: " + productId);
            }

            orderItems.add(new OrderItem(productId, totalQuantity, product.getPrice()));

        }

        for(Map.Entry<Integer, Integer> entry : productQuantities.entrySet()){

            int productId = entry.getKey();
            int totalQuantity = entry.getValue();

            Product product = inventory.findById(productId);

            product.decreaseStock(totalQuantity);
        }

        Order order = new Order(nextOrderId++, orderItems);
        orders.add(order);

        return order;
    }

    public List<Order> getOrders(){
        return Collections.unmodifiableList(orders);
    }

    public void displayOrderHistory(){

        if(orders.isEmpty()){
            System.out.println("No Order Found.");
            return ;
        }

        System.out.println("\n=================== Order History ===================");

        for(Order order : orders){

            System.out.printf("%nOrder ID: %d%n", order.getOrderId());
            System.out.println("Status: " + order.getStatus());

            System.out.printf("%-12s %-12s %-15s %-12s%n",
                "PRODUCT ID", "QUANTITY", "UNIT PRICE", "SUBTOTAL"
            );

            System.out.println("----------------------------------------------------");

            double orderTotal = 0;

            for(OrderItem item : order.getItems()){

                double subtotal = item.getQuantity() * item.getPriceAtPurchase();

                System.out.printf(
                    "%-12d %-12d %-15.2f %-12.2f%n",
                    item.getProductId(),
                    item.getQuantity(),
                    item.getPriceAtPurchase(),
                    subtotal
                );

                orderTotal += subtotal;
            }

            System.out.println("----------------------------------------------------");
            System.out.printf("Order Total: %.2f%n", orderTotal);
            System.out.println("====================================================");

        }
    }

    public void restoreOrders(List<Order> loadedOrders){

        orders.clear();
        orders.addAll(loadedOrders);

        nextOrderId = 1;

        for(Order order : orders){
            if(order.getOrderId() >= nextOrderId){
                nextOrderId = order.getOrderId() +1;
            }
        }
    }
}