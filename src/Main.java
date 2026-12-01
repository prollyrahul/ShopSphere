
import java.util.Scanner;

public class Main{
    public static void main(String[] args){
        Inventory inventory = new Inventory();

        Scanner scanner = new Scanner(System.in);
        int choice;

        do{
            System.out.println("\n1. Add product");
            System.out.println("2. List product");
            System.out.println("3. Increase stock");
            System.out.println("4. Decerease stock");
            System.out.println("5. Exit");
            
            System.out.print("\nEnter  your choice: ");
            choice = scanner.nextInt();
        

            switch(choice){
                case 1:
                    System.out.print("Enter product ID: ");
                    int prodId = scanner.nextInt();
                    scanner.nextLine();
                    
                    System.out.print("Enter product name: ");
                    String prodName = scanner.nextLine();

                    System.out.print("Enter price: ");
                    double prodPrice = scanner.nextDouble();

                    System.out.print("Enter stock quantity: ");
                    int prodStockQuantity = scanner.nextInt();

                    Product newProduct = new Product(prodId, prodName, prodPrice, prodStockQuantity);
                    inventory.addProduct(newProduct);
                    System.out.println("Product added successfully");
                    break;
                case 2:
                    if(inventory.listProducts().isEmpty()){
                        System.out.println("No product Found!");
                        break;
                    }

                    System.out.println("\nList of products in inventory: \n");
                    for(Product product : inventory.listProducts()){
                        System.out.print(product.getId() + " ");
                        System.out.print(product.getName() + " ");
                        System.out.print(product.getPrice() + " ");
                        System.out.println(product.getStockQuantity() + " ");
                    }
                    System.out.println("\nEnd of the List!\n");
                    break;
                case 3:
                    System.out.print("Enter product ID: ");
                    int inId = scanner.nextInt();
                    
                    Product inProduct = inventory.findById(inId);

                    if(inProduct != null){
                        System.out.print("Enter Quantity Amount: ");
                        int inAmount = scanner.nextInt();

                        inProduct.increaseStock(inAmount);
                        break;
                    }
                    System.out.println("\nInvalid Product ID!");
                    break;
                case 4:
                    System.out.print("Enter product ID: ");
                    int deId = scanner.nextInt();
                    
                    Product deProduct = inventory.findById(deId);

                    if(deProduct != null){
                        System.out.print("Enter Quantity Amount: ");
                        int deAmount = scanner.nextInt();

                        deProduct.decreaseStock(deAmount);
                        break;
                    }
                    System.out.println("\nInvalid Product ID!");
                    break;
                case 5:
                    System.out.println("Exiting...!");
                    break;
                default:
                    System.out.println("Invalid Choice!");
            }
        }while(choice != 5);

        scanner.close();
    }
}