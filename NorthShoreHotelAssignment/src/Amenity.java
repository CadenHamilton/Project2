/**
 * Stores the details of a specific charge at the hotel.
 */
public class Amenity {
    private String name;
    private double price;

    /**
     * Constructor for a new Amenity
     *
     * @param name The name of the charge.
     * @param price The price of the item.
     */
    public Amenity(String name, double price) {
        this.name = name;
        this.price = price;
    }

    /**
     * Getter for name
     *
     * @return The String name.
     */
    public String getName() {
        return name;
    }

    /**
     * Getter for price
     *
     * @return The double price.
     */
    public double getPrice() {
        return price;
    }
}
