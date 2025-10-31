import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/**
 * Manages all products and inventory operations.
 * It is responsible for triggering alerts based on stock changes.
 */
public class Warehouse {
    // Using ConcurrentHashMap for thread safety (Bonus Challenge)
    private final Map<String, Product> inventory;
    private final AlertService alertService;

    public Warehouse(AlertService alertService) {
        this.inventory = new ConcurrentHashMap<>();
        this.alertService = alertService; // Dependency Injection of the Alert Service
    }

    /**
     * Adds a new product to the inventory.
     */
    public void addProduct(Product product) {
        if (inventory.containsKey(product.getId())) {
            throw new IllegalArgumentException("Product with ID " + product.getId() + " already exists.");
        }
        inventory.put(product.getId(), product);
        System.out.println("✅ Added Product: " + product.getName());
    }

    /**
     * Increases stock and checks if the product exists.
     */
    public void receiveShipment(String productId, int amount) {
        Product product = getProduct(productId);

        try {
            product.increaseQuantity(amount);
            System.out.printf("⬆️ Shipment received: +%d units of %s. New Quantity: %d.%n", 
                              amount, product.getName(), product.getQuantity());
        } catch (IllegalArgumentException e) {
            System.err.println("Error receiving shipment: " + e.getMessage());
        }
    }

    /**
     * Decreases stock, handles errors, and **triggers the alert** if stock is low.
     */
    public void fulfillOrder(String productId, int amount) {
        Product product = getProduct(productId);

        try {
            // 1. Update Stock
            product.decreaseQuantity(amount);
            System.out.printf("⬇️ Order fulfilled: -%d units of %s. New Quantity: %d.%n", 
                              amount, product.getName(), product.getQuantity());

            // 2. Event Trigger (Observer Pattern in action)
            if (product.isLowStock()) {
                alertService.triggerRestockAlert(product);
            }

        } catch (IllegalStateException e) {
            System.err.println("❌ Order Fulfillment Error: " + e.getMessage());
        } catch (IllegalArgumentException e) {
            System.err.println("❌ Order Fulfillment Error: " + e.getMessage());
        }
    }

    private Product getProduct(String productId) {
        Product product = inventory.get(productId);
        if (product == null) {
            throw new IllegalArgumentException("Product ID " + productId + " not found.");
        }
        return product;
    }

    /** Helper method for demonstration/debugging. */
    public void displayInventory() {
        System.out.println("\n--- Current Inventory ---");
        if (inventory.isEmpty()) {
            System.out.println("Inventory is empty.");
            return;
        }
        inventory.values().forEach(System.out::println);
        System.out.println("-------------------------\n");
    }
}