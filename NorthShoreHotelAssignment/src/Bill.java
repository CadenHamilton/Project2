import java.util.ArrayList;

public class Bill {
    private ArrayList<Amenity> amenities = new ArrayList<>();

    public void addItem(String name, double price) {
        amenities.add(new Amenity(name, price));
    }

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
