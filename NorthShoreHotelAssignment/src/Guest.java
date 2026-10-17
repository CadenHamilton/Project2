
public class Guest {
    public String guestName;
    protected int groupSize;
    protected boolean fancy;
    protected Bill guestBill;
    protected int roomNumber;

    public Guest(String guestName, int groupSize, boolean fancy) {
        this.guestName = guestName;
        this.groupSize = groupSize;
        this.fancy = fancy;
        guestBill = new Bill();
    }

    public void bookRoom() {
        int roomNum = FrontDesk.NSHFrontDesk.findAvailableRoom(groupSize, fancy);
        if(roomNum == 0) {
            System.out.println("No rooms available");
        } else {
            FrontDesk.NSHFrontDesk.bookRoom(roomNum);
            roomNumber = roomNum;
        }
    }

    public void checkOut(int lengthOfStay) {
        Room r = FrontDesk.NSHFrontDesk.rooms[roomNumber - 1];
        guestBill.calculateFinalPrice(roomNumber, lengthOfStay);
        r.setBooked(false);
    }

    public void makePurchase(String name, double price) {
        guestBill.addItem(name, price);
    }

    public String getName() {
        return guestName;
    }
}
