
import java.util.*;

class Product {
    int id;
    String name;
    double price;

    Product(int id, String name, double price) {
        this.id = id;
        this.name = name;
        this.price = price;
    }
}

class CartItem {
    Product product;
    int quantity;

    CartItem(Product product, int quantity) {
        this.product = product;
        this.quantity = quantity;
    }

    double getSubtotal() {
        return product.price * quantity;
    }
}

class ShoppingCart {
    ArrayList<CartItem> items = new ArrayList<>();
    HashMap<Integer, CartItem> cartMap = new HashMap<>();

    void addProduct(Product product, int quantity) {
        if (quantity <= 0) {
            System.out.println("Invalid quantity!");
            return;
        }

        if (cartMap.containsKey(product.id)) {
            CartItem item = cartMap.get(product.id);
            item.quantity += quantity;
        } else {
            CartItem item = new CartItem(product, quantity);
            items.add(item);
            cartMap.put(product.id, item);
        }

        System.out.println("Product added successfully!");
    }

    void removeProduct(int id) {
        CartItem item = cartMap.remove(id);

        if (item != null) {
            items.remove(item);
            System.out.println("Product removed successfully!");
        } else {
            System.out.println("Product not found!");
        }
    }

    void updateQuantity(int id, int quantity) {
        CartItem item = cartMap.get(id);

        if (item == null) {
            System.out.println("Product not found!");
        } else if (quantity <= 0) {
            System.out.println("Invalid quantity!");
        } else {
            item.quantity = quantity;
            System.out.println("Quantity updated successfully!");
        }
    }

    void displayCart() {
        if (items.isEmpty()) {
            System.out.println("Your cart is empty!");
            return;
        }

        System.out.println("\n----- SHOPPING CART -----");

        for (CartItem item : items) {
            System.out.println("ID: " + item.product.id);
            System.out.println("Product: " + item.product.name);
            System.out.println("Price: Rs." + item.product.price);
            System.out.println("Quantity: " + item.quantity);
            System.out.println("Subtotal: Rs." + item.getSubtotal());
            System.out.println("-------------------------");
        }

        System.out.println("Total Amount: Rs." + getTotal());
    }

    double getTotal() {
        double total = 0;

        for (CartItem item : items) {
            total += item.getSubtotal();
        }

        return total;
    }

    void checkout() {
        if (items.isEmpty()) {
            System.out.println("Your cart is empty!");
            return;
        }

        displayCart();
        System.out.println("Checkout successful!");
        System.out.println("Thank you for shopping!");

        items.clear();
        cartMap.clear();
    }
}

public class ShoppingCartManagement {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        ShoppingCart cart = new ShoppingCart();

        Product[] products = {
            new Product(101, "Laptop", 50000),
            new Product(102, "Mobile", 20000),
            new Product(103, "Headphones", 1000)
        };

        int choice;

        do {
            System.out.println("\n===== ONLINE SHOPPING CART =====");
            System.out.println("1. View Products");
            System.out.println("2. Add Product");
            System.out.println("3. Remove Product");
            System.out.println("4. Update Quantity");
            System.out.println("5. View Cart");
            System.out.println("6. Checkout");
            System.out.println("7. Exit");
            System.out.print("Enter your choice: ");

            choice = sc.nextInt();

            switch (choice) {

                case 1:
                    System.out.println("\nAvailable Products:");
                    for (Product p : products) {
                        System.out.println(p.id + " - " +
                            p.name + " - Rs." + p.price);
                    }
                    break;

                case 2:
                    System.out.print("Enter Product ID: ");
                    int addId = sc.nextInt();

                    Product selected = null;

                    for (Product p : products) {
                        if (p.id == addId) {
                            selected = p;
                            break;
                        }
                    }

                    if (selected == null) {
                        System.out.println("Invalid Product ID!");
                    } else {
                        System.out.print("Enter Quantity: ");
                        int qty = sc.nextInt();
                        cart.addProduct(selected, qty);
                    }
                    break;

                case 3:
                    System.out.print("Enter Product ID to remove: ");
                    cart.removeProduct(sc.nextInt());
                    break;

                case 4:
                    System.out.print("Enter Product ID: ");
                    int updateId = sc.nextInt();

                    System.out.print("Enter New Quantity: ");
                    int newQty = sc.nextInt();

                    cart.updateQuantity(updateId, newQty);
                    break;

                case 5:
                    cart.displayCart();
                    break;

                case 6:
                    cart.checkout();
                    break;

                case 7:
                    System.out.println("Thank you!");
                    break;

                default:
                    System.out.println("Invalid choice!");
            }

        } while (choice != 7);

        sc.close();
    }
}
