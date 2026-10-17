public class Main {
    void main() {
        Guest guest1 = new Guest("Cheryl", 2, false);
        Guest guest2 = new Guest("Darryl", 3, false);
        Guest guest3 = new Guest("Beryl", 2, true);
        guest1.bookRoom();
        guest2.bookRoom();
        guest3.bookRoom();

        guest1.makePurchase("Breakfast", 10);
        guest1.makePurchase("Fishing Lessons", 50);
        guest3.makePurchase("Chocolates", 30);
        guest3.makePurchase("Fiji Water Cooler", 60);

        Auction auc = new Auction("Rare Bear", 50, 10);

        auc.bid(guest3, 60);
        auc.bid(guest1, 70);
        auc.sell();

        Auction auc2 = new Auction("Golden Fish Statue", 100, 10);

        auc2.bid(guest2, 110);
        auc2.bid(guest1, 120);
        auc2.bid(guest3,130);
        auc2.sell();

        guest1.checkOut(4);
        guest2.checkOut(2);
        guest3.checkOut(6);
    }
}

