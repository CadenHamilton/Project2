/**
 * Holds all of the rooms and room data, allows Guests to check in and out of them.
 */
public class FrontDesk {
    public static class NSHFrontDesk {
        static Room r1 = new Room(2, false);
        static Room r2 = new Room(2, false);
        static Room r3 = new Room(2, true);
        static Room r4 = new Room(4, false);
        static Room r5 = new Room(4, false);
        static Room r6 = new Room(4, true);
        static Room r7 = new Room(6, true);
        static Room r8 = new Room(8, true);
        static Room[] rooms = new Room[]{r1, r2, r3, r4, r5, r6, r7, r8};

        /**
         * Finds the first available room given the Guest's information.
         *
         * @param groupSize Size of the group looking for a room
         * @param fancy Whether or not the group is looking for a fancy room
         * @return The first suitable room number, or 0 if there are none.
         */
        public static int findAvailableRoom(int groupSize, boolean fancy) {
            int roomNumber = 1;
            for (Room r : rooms) {
                if (r.getCapacity() >= groupSize && r.isFancy() == fancy && !r.isBooked()) {
                    return roomNumber;
                }
                roomNumber += 1;
            }
            return 0;
        }

        /**
         * Books a room.
         * @param roomNumber Room number of the room that will be booked.
         */
        public static void bookRoom(int roomNumber) {
            rooms[roomNumber - 1].setBooked(true);
        }

        /**
         * Prints details of all of the rooms, for testing.
         */
        public static void printRooms() {
            int num = 1;
            for(Room r : rooms) {
                System.out.println("Room #" + num + ": " + r.calculateRoomPrice(2) + " " + r.isBooked());
                num += 1;
            }
            System.out.println();
        }
    }
}
