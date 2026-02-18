import java.text.NumberFormat;

/**
 * The Item class represents a product that can be purchased.
 * An item can have either a single price or a bulk price.
 */
public class Item {

    // Name of the item
    private String name;

    // Single item price
    private double price;

    // Bulk quantity (example: 10 items)
    private int bulkQuantity;

    // Bulk price (example: $19.99 for 10 items)
    private double bulkPrice;

    // True if item has bulk pricing
    private boolean hasBulk;

    /**
     * Constructor for items without bulk pricing.
     * @param name the name of the item
     * @param price the single item price
     */
    public Item(String name, double price) {
        if (price < 0) {
            throw new IllegalArgumentException("Price cannot be negative.");
        }
        this.name = name;
        this.price = price;
        this.hasBulk = false;
    }

    /**
     * Constructor for items with bulk pricing.
     * @param name the name of the item
     * @param price single item price
     * @param bulkQuantity quantity needed for bulk price
     * @param bulkPrice price for the bulk quantity
     */
    public Item(String name, double price, int bulkQuantity, double bulkPrice) {
        if (price < 0 || bulkQuantity < 0 || bulkPrice < 0) {
            throw new IllegalArgumentException("Values cannot be negative.");
        }
        this.name = name;
        this.price = price;
        this.bulkQuantity = bulkQuantity;
        this.bulkPrice = bulkPrice;
        this.hasBulk = true;
    }

    /**
     * Computes the price for a given quantity of this item.
     * Uses bulk pricing if available.
     * @param quantity number of items ordered
     * @return total price
     */
    public double priceFor(int quantity) {
        if (quantity < 0) {
            throw new IllegalArgumentException("Quantity cannot be negative.");
        }

        // If item does not have bulk pricing
        if (!hasBulk) {
            return quantity * price;
        }

        // Calculate how many bulk sets are used
        int bulkSets = quantity / bulkQuantity;

        // Calculate leftover items
        int remainder = quantity % bulkQuantity;

        // Total price = bulk sets + leftover single items
        return (bulkSets * bulkPrice) + (remainder * price);
    }

    /**
     * Returns a String representation of this item.
     * Example: Button, $0.99 (10 for $5.00)
     */
    public String toString() {
        NumberFormat nf = NumberFormat.getCurrencyInstance();
        String result = name + ", " + nf.format(price);

        // Add bulk pricing info if applicable
        if (hasBulk) {
            result += " (" + bulkQuantity + " for " + nf.format(bulkPrice) + ")";
        }

        return result;
    }
}