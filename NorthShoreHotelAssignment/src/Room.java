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
            return 150 + (30 * (capacity + 2) * lengthOfStay);
        } else {
            return (15 * (capacity + 2) * lengthOfStay);
        }
    }

    public int getCapacity() {
        return capacity;
    }

    public boolean isFancy() {
        return fancy;
    }

    public boolean isBooked() {
        return booked;
    }

    public void setBooked(boolean booked) {
        this.booked = booked;
    }
}
