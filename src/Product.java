public class Product{

    private int id;
    private String name;
    private double price;
    private int stockQuantity;

    public Product(int id, String name, double price, int stockQuantity){

        if(id <= 0){
            throw new IllegalArgumentException("Product ID must be positive.");
        }

        if(name == null || name.isBlank()){
            throw new IllegalArgumentException("Empty name feild.");
        }

        if(!Double.isFinite(price) || price <= 0){
            throw new IllegalArgumentException("Product price must be a valid positive number.");
        }

        if(stockQuantity < 0){
            throw new IllegalArgumentException("Initial stock cannot be negative.");
        }

        this.id = id;
        this.name = name;
        this.price = price;
        this.stockQuantity = stockQuantity;
    }

    public int getId(){
        return id;
    }

    public String getName(){
        return name;
    }

    public double getPrice(){
        return price;
    }

    public int getStockQuantity(){
        return stockQuantity;
    }

    public void increaseStock(int amount){

        if(amount<=0){
            System.out.println("Amount must be positive.");
            return;
        }

        stockQuantity += amount;

    }

    public void decreaseStock(int amount){
        if(amount<=0){
            System.out.println("Amount must be posistive.");
            return;
        }

        if(amount>stockQuantity){
            System.out.println("Insufficient Stock.");
            return;
        }

        stockQuantity -=amount;
    }
}