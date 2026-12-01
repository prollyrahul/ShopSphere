import java.util.*;

public class Inventory{

    private List<Product> products = new ArrayList<>();

    public void addProduct(Product product){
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
        return products; 
    }

}