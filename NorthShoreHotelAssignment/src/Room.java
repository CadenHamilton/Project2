public class Room {
    private int capacity;
    private boolean fancy;
    private boolean booked;

    public Room(int capacity, boolean fancy) {
        this.capacity = capacity;
        this.fancy = fancy;
        booked = false;
    }

    public double calculateRoomPrice(int lengthOfStay) {
        if(fancy) {
            return 150 + (100 * capacity * lengthOfStay);
        } else {
            return 50 + (50 * capacity * lengthOfStay);
        }
    }
}
