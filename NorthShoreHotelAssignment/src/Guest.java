/**
 * Represents a hotel Guest, with their own group size, preferences, Bill, and their room number.
 */
public class Guest {
    public String guestName;
    protected int groupSize;
    protected boolean fancy;
    protected Bill guestBill;
    protected int roomNumber;

    /**
     * Constructor that creates a new Guest checking in.
     *
     * @param guestName The name of the guest.
     * @param groupSize The size of the guest's group.
     * @param fancy Whether the guest prefers a fancy room or not.
     */
    public Guest(String guestName, int groupSize, boolean fancy) {
        this.guestName = guestName;
        this.groupSize = groupSize;
        this.fancy = fancy;
        guestBill = new Bill();
    }

    /**
     * Uses the FrontDesk to find an available, suitable room, or prints "No rooms available" if none are.
     */
    public void bookRoom() {
        int roomNum = FrontDesk.NSHFrontDesk.findAvailableRoom(groupSize, fancy);
        if(roomNum == 0) {
            System.out.println("No rooms available");
            System.out.println();
        } else {
            FrontDesk.NSHFrontDesk.bookRoom(roomNum);
            roomNumber = roomNum;
        }
    }

    /**
     * Checks a guest out of their room, calculating the total for their bill and making the room available again.
     *
     * @param lengthOfStay The amount of days the guest stayed for.
     */
    public void checkOut(int lengthOfStay) {
        System.out.println("Guest: " + guestName);
        Room r = FrontDesk.NSHFrontDesk.rooms[roomNumber - 1];
        guestBill.calculateFinalPrice(roomNumber, lengthOfStay);
        r.setBooked(false);
    }

    /**
     * Adds an Amenity to the guestBill
     *
     * @param name The name of the amenity.
     * @param price The cost of the amenity.
     */
    public void makePurchase(String name, double price) {
        guestBill.addItem(name, price);
    }

    /**
     * Getter for name.
     *
     * @return The guest's name.
     */
    public String getName() {
        return guestName;
    }
}
