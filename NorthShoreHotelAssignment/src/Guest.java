
public class Guest {
    public String guestName;
    protected int groupSize;
    protected int lengthOfStay;
    protected boolean fancy;
    protected Bill guestBill;
    protected int roomNumber;

    public Guest(String guestName, int groupSize, int lengthOfStay, boolean fancy) {
        this.guestName = guestName;
        this.groupSize = groupSize;
        this.lengthOfStay = lengthOfStay;
        this.fancy = fancy;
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
}
