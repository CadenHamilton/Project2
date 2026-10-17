public class Auction {
    private String itemName;
    private double currentPrice;
    private Guest highestBidder;
    private double increment;
    private boolean available;

    public Auction(String itemName, double currentPrice, double increment) {
        this.itemName = itemName;
        this.currentPrice = currentPrice;
        this.increment = increment;
        System.out.println(itemName + " is going for $" + currentPrice);
        available = true;
    }

    public void bid(Guest bidder, double bid) {
        if(available) {
            if (bid >= currentPrice + increment) {
                currentPrice = bid;
                highestBidder = bidder;
                System.out.println(bidder.getName() + " bids $" + bid + " on " + itemName);
            }
        }
    }
    public void sell() {
        if(available) {
            System.out.println(itemName + " SOLD to " + highestBidder.getName() + " for $" + currentPrice);
            System.out.println();
            highestBidder.makePurchase(itemName + " (Auction)", currentPrice);
            available = false;
        }
    }
}
