import java.io.*;
import java.util.*;

public class FileStorage {
    private static final String PRODUCT_FILE = "product.txt";
    private static final String ORDER_FILE = "order.txt";

    public void saveProducts(Inventory inventory){

        try(
            BufferedWriter writer = new BufferedWriter(
                new FileWriter(PRODUCT_FILE)
            )
        ){
            for(Product product : inventory.listProducts()){
                String line = product.getId() + " %$$% "
                            + product.getName() + " %$$% "
                            + product.getPrice() + " %$$% "
                            + product.getStockQuantity();

                writer.write(line);
                writer.newLine();
            }
        }
        catch(IOException e){
            System.out.println("Error Savaing Products" + e.getMessage());
        }
    }

    public void loadProducts(Inventory inventory){

        File file = new File(PRODUCT_FILE);

        if(!file.exists()){
            return;
        }

        List<Product> loadedProducts = new ArrayList<>();
        try(
            BufferedReader reader = new BufferedReader(
                new FileReader(file)
            )
        ){
            String line;

            while((line = reader.readLine()) != null){

                String[] data = line.split(" %\\$\\$% ", -1);

                if (data.length != 4) {
                    throw new IllegalArgumentException("Invalid product record: " + line);
                }

                int id = Integer.parseInt(data[0]);
                String name = data[1];
                double price = Double.parseDouble(data[2]);
                int stock = Integer.parseInt(data[3]);

                Product product = new Product(id, name, price, stock);
                loadedProducts.add(product);
            }

            for (Product product : loadedProducts) {
                inventory.addProduct(product);
            }
        }
        catch(IOException | IllegalArgumentException e){
            System.out.println("Error loading products: " + e.getMessage());
        }
    }

    public void saveOrders(List<Order> orders){

        try(
            BufferedWriter writer = new BufferedWriter(
                new FileWriter(ORDER_FILE))
        ){
            for(Order order : orders){
                writer.write(
                    "ORDER %$$% " + order.getOrderId()
                    + " %$$% " + order.getStatus().name()
                );

                writer.newLine();

                for(OrderItem item : order.getItems()){
                    writer.write(
                        "ITEM %$$% " + item.getProductId() + " %$$% "
                        + item.getQuantity() + " %$$% "
                        + item.getPriceAtPurchase()
                    );

                    writer.newLine();
                }
            }

        }catch(IOException e){
            System.out.println("Error saving orders: " + e.getMessage());
        }
    }

    public List<Order> loadOrders(){

        List<Order> loadedOrders = new ArrayList<>();
        File file = new File(ORDER_FILE);

        if(!file.exists()){
            return loadedOrders;
        }

        try(
            BufferedReader reader = new BufferedReader(
                new FileReader(ORDER_FILE)
            )
        ){

            String line;
            int orderId = 0;
            Order.Status status = null;
            List<OrderItem> items = new ArrayList<>();

            while((line = reader.readLine()) != null){

                String[] data = line.split(" %\\$\\$% ", -1);

                if(data[0].equals("ORDER")){
                    if(data.length != 3){
                        throw new IllegalArgumentException("Invalid order record.");
                    }

                    if(status != null){
                        Order order = new Order(orderId, items);
                        order.setStatus(status);
                        loadedOrders.add(order);
                    }

                    orderId = Integer.parseInt(data[1]);
                    status = Order.Status.valueOf(data[2]);
                    items = new ArrayList<>();
                }else if(data[0].equals("ITEM")){
                    if(data.length != 4 || status == null){
                        throw new IllegalArgumentException("Invalid Order Items.");
                    }

                    int productId = Integer.parseInt(data[1]);
                    int quantity = Integer.parseInt(data[2]);
                    double price = Double.parseDouble(data[3]);

                    items.add(new OrderItem(productId, quantity, price));
                }else{
                    throw new IllegalArgumentException("Unknow Record Type.");
                }
            }

            if(status != null){
                Order order = new Order(orderId, items);
                order.setStatus(status);
                loadedOrders.add(order);
            }
        }
        catch(IOException | IllegalArgumentException e){
            System.out.println("Error loading orders: " + e.getMessage());
            return new ArrayList<>();
        }

        return loadedOrders;
    }
}
