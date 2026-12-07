import java.util.*;

public class Inventory{

    private List<Product> products = new ArrayList<>();

    public void addProduct(Product product){

        if(product == null){
            throw new IllegalArgumentException("Product cannot be null!");
        }
        if(findById(product.getId()) != null){
            throw new IllegalArgumentException("Product Id already exist!");
        }

        products.add(product);
    }

    public Product findById(int id){

        for(Product product : products){
            if(product.getId() == id){
                return product;
            }
        }

        return null;
    }

    public List<Product> listProducts(){
        return Collections.unmodifiableList(products);
    }

    public void displayProducts(){
        if(products.isEmpty()){
            System.out.println("No products avaiable.");
            return;
        }

        System.out.println("\n====================== Products ======================");

        System.out.printf("%-10s %-20s %-15s %-10s%n",
            "ID", "NAME", "PRICE", "STOCK"
        );

        System.out.println("-------------------------------------------------------");

        for(Product product : products){
            System.out.printf("%-10s %-20s %-15.2f %-10d%n",
                product.getId(),
                product.getName(),
                product.getPrice(),
                product.getStockQuantity()
            );
        }
    }

}