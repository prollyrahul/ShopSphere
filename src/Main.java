
import java.util.InputMismatchException;
import java.util.Scanner;

public class Main{
    public static void main(String[] args){

        Inventory inventory = new Inventory();
        OrderService orderService = new OrderService(inventory);
        Cart cart = new Cart(inventory);

        FileStorage fileStorage = new FileStorage();

        fileStorage.loadProducts(inventory);
        orderService.restoreOrders(fileStorage.loadOrders());

        Scanner scanner = new Scanner(System.in);
        int choice;

        do{
            System.out.println("\n========== ShopSphere ==========");
            System.out.println("1. Customer");
            System.out.println("2. Admin/Seller");
            System.out.println("3. Exit");

            System.out.print("Enter Your Choice: ");
            choice = scanner.nextInt();

            switch(choice){
                case 1:
                    customerMenu(inventory, orderService, cart, scanner);
                    break;
                case 2:
                    adminMenu(inventory, orderService, scanner);
                    break;
                case 3:
                    fileStorage.saveProducts(inventory);
                    fileStorage.saveOrders(orderService.getOrders());
                    System.out.println("Exiting...!");
                    break;
                default:
                    System.out.println("Invalid Choice!");
            }
        }while(choice != 3);

        scanner.close();
    }

    private static void customerMenu(
            Inventory inventory, OrderService orderService,Cart cart, Scanner scanner
        ){

        int choice;

        do{
            System.out.println("\n========== CUSTOMER MENU ========== ");
            System.out.println("1. View Products");
            System.out.println("2. Add to Cart");
            System.out.println("3. View Cart");
            System.out.println("4. Update Cart Quantity");
            System.out.println("5. Remove from Cart");
            System.out.println("6. Place Order");
            System.out.println("7. View Order History");
            System.out.println("8. Back to Main Menu");

            System.out.print("Enter your choice: ");
            choice = scanner.nextInt();

            switch(choice){
                case 1:
                    listProducts(inventory);
                    break;
                case 2:
                    addToCart(cart, scanner);
                    break;
                case 3:
                    viewCart(cart);
                    break;
                case 4:
                    updateCartQuantity(cart, scanner);
                    break;
                case 5:
                    removeFromCart(cart, scanner);
                    break;
                case 6:
                    placeOrder(cart, orderService);
                    break;
                case 7:
                    viewOrderHistory(orderService);
                    break;
                case 8:
                    System.out.println("Back to Main Menu");
                    break;
                default:
                    System.out.println("Invalid Choice!");
            }
        }while(choice != 8);
    }

    private static void adminMenu(
            Inventory inventory, OrderService orderService, Scanner scanner
        ){

        int choice;

        do{
            System.out.println("========== ADMIN / SELLER MENU ==========");
            System.out.println("1. Add Product");
            System.out.println("2. View Products");
            System.out.println("3. Increase Stock");
            System.out.println("4. Decrease Stock");
            System.out.println("5. View All Orders");
            System.out.println("6. Back to Main Menu");

            System.out.print("Enter Your Choice: ");
            choice = scanner.nextInt();

            switch (choice) {
                case 1:
                    addProduct(inventory, scanner);
                    break;
                case 2:
                    listProducts(inventory);
                    break;
                case 3:
                    increaseStock(inventory, scanner);
                    break;
                case 4:
                    decreaseStock(inventory, scanner);
                    break;
                case 5:
                    viewOrderHistory(orderService);
                    break;
                case 6:
                    System.out.println("Back to Main Menu");
                    break;
                default:
                    System.out.println("Invalid Choice!");
            }
        }while(choice != 6);
    }

    private static void addToCart(Cart cart, Scanner scanner){
        try{
            System.out.print("Enter Product ID: ");
            int id = scanner.nextInt();

            System.out.print("Enter Quantity: ");
            int quantity = scanner.nextInt();

            cart.addItem(id, quantity);
            System.out.println("Item added to cart.");
        }
        catch(InputMismatchException e){
            System.out.println("ERROR: Please enter the correct data type.");
            scanner.nextLine();
        }
        catch(IllegalArgumentException e){
            System.out.println("ERROR: " + e.getMessage());
        }
    }

    private static void viewCart(Cart cart){
        cart.displayCart();
    }

    private static void updateCartQuantity(Cart cart, Scanner scanner){
        try{
            System.out.print("Enter product ID: ");
            int id = scanner.nextInt();

            System.out.print("Enter Quantity: ");
            int quantity =  scanner.nextInt();

            cart.updateQuantity(id, quantity);
            System.out.println("Item updated on your cart.");
        }
        catch(InputMismatchException e){
            System.out.println("ERROR: Please enter the correct data type.");
            scanner.nextLine();
        }
        catch(IllegalArgumentException e){
            System.out.println("ERROR: " + e.getMessage());
        }

    }

    private static void removeFromCart(Cart cart, Scanner scanner){
        try{
            System.out.print("Enter Product ID: ");
            int id = scanner.nextInt();

            cart.removeItem(id);
            System.out.print("Item removed from your cart.");
        }
        catch(InputMismatchException e){
            System.out.println("ERROR: Please enter the correct data type.");
            scanner.nextLine();
        }
        catch(IllegalArgumentException e){
            System.out.println("ERROR: " + e.getMessage());
        }
    }

    private static void placeOrder(Cart cart, OrderService orderService){
        try{
            Order order = orderService.placeOrder(cart.getItems());

            System.out.println("Order placed Successfully.");
            System.out.println("Order ID: " + order.getOrderId());

            cart.clearCart();
        }
        catch(IllegalArgumentException e){
            System.out.println("ERROR: " + e.getMessage());
        }

    }

    private static void viewOrderHistory(OrderService orderService){
        orderService.displayOrderHistory();
    }

    private static void addProduct(Inventory inventory, Scanner scanner){

        try{
            System.out.print("Enter product ID: ");
            int id = scanner.nextInt();
            scanner.nextLine();

            System.out.print("Enter product name: ");
            String name = scanner.nextLine();

            System.out.print("Enter price: ");
            double price = scanner.nextDouble();

            System.out.print("Enter stock quantity: ");
            int stockQuantity = scanner.nextInt();

            Product product = new Product(id, name, price, stockQuantity);

            inventory.addProduct(product);
            System.out.println("PRODUCT ADDED!");

        }
        catch(InputMismatchException e){
            System.out.println("ERROR: Please enter the correct data type.");
            scanner.nextLine();
        }
        catch(IllegalArgumentException e){
            System.out.println("ERROR: " + e.getMessage());
        }
    }

    private static void listProducts(Inventory inventory){
        inventory.displayProducts();
    }

    private static void increaseStock(Inventory inventory, Scanner scanner){

        try{
            System.out.print("Enter product ID: ");
            int id = scanner.nextInt();

            Product product = inventory.findById(id);

            if(product == null){
                System.out.println("Invalid product ID.");
                return;
            }

            System.out.println("Enter Quantity Amount: ");
            int amount = product.getStockQuantity();
            product.increaseStock(amount);
        }
        catch(InputMismatchException e){
            System.out.println("ERROR: Please enter the correct data type.");
            scanner.nextLine();
        }
        catch(IllegalArgumentException e){
            System.out.println("ERROR: " + e.getMessage());
        }
    }

    private  static void decreaseStock(Inventory inventory, Scanner scanner){
        try{
            System.out.print("Enter product ID: ");
            int id = scanner.nextInt();

            Product product = inventory.findById(id);

            if(product == null){
                System.out.println("Invalid product ID.");
                return;
            }
            System.out.println("Enter Quantity Amount: ");
            int amount = scanner.nextInt();

            product.decreaseStock(amount);

        }
        catch(InputMismatchException e){
            System.out.println("ERROR: Please enter the correct data type.");
            scanner.nextLine();
        }
        catch(IllegalArgumentException e){
            System.out.println("ERROR: " + e.getMessage());
        }
    }
}