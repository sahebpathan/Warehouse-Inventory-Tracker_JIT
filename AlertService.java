/**
 * The 'Observer' interface in the Observer pattern.
 * Defines the method for receiving updates (alerts).
 */
public interface AlertService {
    void triggerRestockAlert(Product product);
}