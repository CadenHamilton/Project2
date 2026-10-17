/**
 * Stores the details and availability of a particular room.
 */
public class Room {
    private int capacity;
    private boolean fancy;
    private boolean booked;

    /**
     * Constructor for a new Room.
     *
     * @param capacity The capacity of the room.
     * @param fancy Whether the room is fancy or not.
     */
    public Room(int capacity, boolean fancy) {
        this.capacity = capacity;
        this.fancy = fancy;
        booked = false;
    }

    /**
     * Calculates the room's price for the final Bill.
     *
     * @param lengthOfStay The length of the Guest's stay.
     * @return The final price of the room.
     */
    public double calculateRoomPrice(int lengthOfStay) {
        if(fancy) {
            return (25 * (capacity + 2) * lengthOfStay);
        } else {
            return (15 * (capacity + 2) * lengthOfStay);
        }
    }

    /**
     * Getter for capacity.
     *
     * @return capacity of the room.
     */
    public int getCapacity() {
        return capacity;
    }

    /**
     * Getter for fancy.
     *
     * @return Whether the room is fancy or not.
     */
    public boolean isFancy() {
        return fancy;
    }

    /**
     * Getter for booked.
     *
     * @return Whether the room is booked or not.
     */
    public boolean isBooked() {
        return booked;
    }

    /**
     * Sets the booked status of the room.
     *
     * @param booked The new booked status.
     */
    public void setBooked(boolean booked) {
        this.booked = booked;
    }
}
