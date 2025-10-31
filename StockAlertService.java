/**
 * A concrete 'Observer' that handles the specific action of alerting.
 */
public class StockAlertService implements AlertService {
    @Override
    public void triggerRestockAlert(Product product) {
        System.out.println("🚨 **RESTOCK ALERT** 🚨");
        System.out.printf("Low stock for %s (ID: %s) – only %d left! Threshold is %d.%n",
                          product.getName(), product.getId(), product.getQuantity(), product.getReorderThreshold());
        System.out.println("-------------------------------------");
    }
}