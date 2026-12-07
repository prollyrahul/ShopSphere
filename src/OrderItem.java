public class OrderItem{

    private int productId;
    private int quantity;
    private double priceAtPurchase;

    public OrderItem(int productId, int quantity, double priceAtPurchase){

        if(productId <= 0){
            throw new IllegalArgumentException("Product ID must be positive.");
        }
        if(quantity <= 0){
            throw new IllegalArgumentException("Order quantity must be positive.");
        }
        if(!Double.isFinite(priceAtPurchase) || priceAtPurchase <= 0){
            throw new IllegalArgumentException("Purchase price must be a valid positive number.");
        }

        this.productId = productId;
        this.quantity = quantity;
        this.priceAtPurchase = priceAtPurchase;
    }

    public int getProductId(){
        return productId;
    }
    public int getQuantity(){
        return quantity;
    }
    public double getPriceAtPurchase(){
        return priceAtPurchase;
    }
}