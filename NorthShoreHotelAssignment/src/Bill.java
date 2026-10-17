import java.util.ArrayList;

/**
 * Stores all of the Amenities that a guest has purchased. All purchases are non-refundable!
 */
public class Bill {
    private ArrayList<Amenity> amenities = new ArrayList<>();

    /**
     * Adds an item to the ArrayList amenities
     *
     * @param name The name of the amenity
     * @param price The price of the amenity
     */
    public void addItem(String name, double price) {
        if(price >= 0) {
            amenities.add(new Amenity(name, price));
        }
    }

    /**
     * Calculates the final price of the Guest's stay.
     *
     * @param roomNum The room number that was stayed in.
     * @param lengthOfStay The amount of days the Guest stayed for.
     * @return The final total of all costs.
     */
    public double calculateFinalPrice(int roomNum, int lengthOfStay) {
        double finalPrice = 0;
        double roomPrice = FrontDesk.NSHFrontDesk.rooms[roomNum - 1].calculateRoomPrice(lengthOfStay);
        System.out.println("Room #" + roomNum + ", " + lengthOfStay + " days");
        System.out.println("Room charge: $" + roomPrice);
        System.out.println("................");
        System.out.println("Amenities: " + amenities.size());
        System.out.println();
        finalPrice += roomPrice;
        for(Amenity a : amenities) {
            System.out.println(a.getName() + ": $" + a.getPrice());
            finalPrice += a.getPrice();
        }
        System.out.println("................");
        System.out.println("Final Price: $" + finalPrice);
        System.out.println();
        return finalPrice;
    }
}
