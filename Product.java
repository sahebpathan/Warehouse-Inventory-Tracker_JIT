/**
 * Represents a product with inventory details.
 * It is the 'Subject' in the Observer pattern, which observers (Warehouse)
 * will manage and check for low stock conditions.
 */
public class Product {
    private final String id;
    private final String name;
    private int quantity;
    private final int reorderThreshold;

    public Product(String id, String name, int initialQuantity, int reorderThreshold) {
        if (id == null || id.isEmpty() || name == null || name.isEmpty() || reorderThreshold < 0 || initialQuantity < 0) {
            throw new IllegalArgumentException("Invalid product parameters.");
        }
        this.id = id;
        this.name = name;
        this.quantity = initialQuantity;
        this.reorderThreshold = reorderThreshold;
    }

    // --- Accessor Methods (Encapsulation) ---

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public int getQuantity() {
        return quantity;
    }

    public int getReorderThreshold() {
        return reorderThreshold;
    }

    // --- Mutator Methods ---

    /** Increases stock level (Shipment arrival). */
    public void increaseQuantity(int amount) {
        if (amount <= 0) {
            throw new IllegalArgumentException("Shipment amount must be positive.");
        }
        this.quantity += amount;
    }

    /** Decreases stock level (Order fulfillment). */
    public void decreaseQuantity(int amount) {
        if (amount <= 0) {
            throw new IllegalArgumentException("Order amount must be positive.");
        }
        if (this.quantity < amount) {
            throw new IllegalStateException("Insufficient stock for product ID: " + id);
        }
        this.quantity -= amount;
    }

    /** Checks if the current quantity is below the reorder threshold. */
    public boolean isLowStock() {
        return this.quantity < this.reorderThreshold;
    }

    @Override
    public String toString() {
        return String.format("Product [ID: %s, Name: %s, Qty: %d, Threshold: %d]",
                             id, name, quantity, reorderThreshold);
    }
}