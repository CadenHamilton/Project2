import java.util.ArrayList;

public class Bill {
    private ArrayList<Amenity> amenities = new ArrayList<>();

    public void addItem(String name, double price) {
        amenities.add(new Amenity(name, price));
    }

    public double calculateFinalPrice(int roomNum, int lengthOfStay) {
        double finalPrice = 0;
        double roomPrice = FrontDesk.NSHFrontDesk.rooms[roomNum - 1].calculateRoomPrice(lengthOfStay);
        System.out.println("Room charge: " + roomPrice);
        finalPrice += roomPrice;
        for(Amenity a : amenities) {
            System.out.println(a.getName() + ": " + a.getPrice());
            finalPrice += a.getPrice();
        }
        return finalPrice;
    }
}
