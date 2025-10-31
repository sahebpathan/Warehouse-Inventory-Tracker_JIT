/**
 * Main application to demonstrate the event-based inventory tracker.
 */
public class InventoryTrackerApp {

    public static void main(String[] args) {
        System.out.println("--- Warehouse Inventory Tracker Simulation ---");

        // 1. Setup the Alert Service and the Warehouse
        AlertService alertService = new StockAlertService();
        Warehouse mainWarehouse = new Warehouse(alertService);

        // --- Workflow 1: Laptop ---
        System.out.println("\n*** Workflow: Laptop ***");
        
        // Add a new product "Laptop" with initial stock 0 and threshold 5.
        Product laptop = new Product("LPT001", "Laptop", 0, 5);
        mainWarehouse.addProduct(laptop);

        // Receive a shipment of 10 units (total = 10).
        mainWarehouse.receiveShipment("LPT001", 10);
        mainWarehouse.displayInventory();

        // Fulfill 6 orders (remaining = 4).
        System.out.println("Attempting to fulfill 6 orders...");
        mainWarehouse.fulfillOrder("LPT001", 6);
        
        // System automatically triggers alert: “Low stock for Laptop – only 4 left!”

        // --- Workflow 2: Tablet (Error Handling) ---
        System.out.println("\n*** Workflow: Tablet (Error Handling) ***");

        // Add a product "Tablet" with initial stock 5 and threshold 3.
        Product tablet = new Product("TBL002", "Tablet", 5, 3);
        mainWarehouse.addProduct(tablet);
        mainWarehouse.displayInventory();

        // Fulfill 3 orders (remaining = 2). Should trigger alert.
        System.out.println("Attempting to fulfill 3 orders...");
        mainWarehouse.fulfillOrder("TBL002", 3);

        // Attempt to fulfill 5 more orders (Insufficient Stock Error).
        System.out.println("Attempting to fulfill 5 more orders (Error expected)...");
        mainWarehouse.fulfillOrder("TBL002", 5); // This will print the error message

        // Attempt operation on non-existent product (Invalid ID Error).
        System.out.println("Attempting operation on non-existent product (Error expected)...");
        try {
            mainWarehouse.receiveShipment("NONEXISTENT", 1);
        } catch (IllegalArgumentException e) {
            System.err.println("❌ Operation Failed: " + e.getMessage());
        }
    }
}