public class FrontDesk {
    private Room[] rooms;

    public FrontDesk() {

        Room r1 = new Room(2, false);
        Room r2 = new Room(2, false);
        Room r3 = new Room(2, true);
        Room r4 = new Room(4, false);
        Room r5 = new Room(4, false);
        Room r6 = new Room(4, true);
        Room r7 = new Room(6, true);
        Room r8 = new Room(8, true);
        rooms = new Room[] {r1, r2, r3, r4, r5, r6, r7, r8};

    }
}
