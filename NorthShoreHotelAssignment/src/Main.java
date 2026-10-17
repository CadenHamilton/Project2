public class Main {
    void main() {
        System.out.println("Hotel Start!");

        Guest guest1 = new Guest("Cheryl", 3, false);
        Guest guest2 = new Guest("Evil Cheryl", 30, false);
        Guest guest3 = new Guest("Darryl", 3, false);
        Guest guest4 = new Guest("Beryl", 3, false);
        guest1.bookRoom();
        guest2.bookRoom();
        guest3.bookRoom();
        guest4.bookRoom();
        FrontDesk.NSHFrontDesk.printRooms();

        guest1.checkOut(4);
        FrontDesk.NSHFrontDesk.printRooms();
    }
}

