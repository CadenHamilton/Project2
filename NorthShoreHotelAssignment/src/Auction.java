/**
 * Holds an auction for the guests to participate in, the highest bidder at the end wins the item.
 */
public class Auction {
    private String itemName;
    private double currentPrice;
    private Guest highestBidder;
    private double increment;
    private boolean available;

    /**
     * Constructor for a new Auction, and prints out that the auction has started.
     *
     * @param itemName The name of the item being auctioned.
     * @param currentPrice The starting price of the item.
     * @param increment The minimum increase in price for a bid to be counted.
     */
    public Auction(String itemName, double currentPrice, double increment) {
        this.itemName = itemName;
        this.currentPrice = currentPrice;
        this.increment = increment;
        System.out.println(itemName + " is going for $" + currentPrice);
        available = true;
    }

    /**
     * Attempts to place a new bid for the item, only placed if the bid is enough of an increase.
     *
     * @param bidder The Guest who is bidding.
     * @param bid The price being offered by the guest.
     */
    public void bid(Guest bidder, double bid) {
        if(available) {
            if (bid >= currentPrice + increment) {
                currentPrice = bid;
                highestBidder = bidder;
                System.out.println(bidder.getName() + " bids $" + bid + " on " + itemName);
            }
        }
    }

    /**
     * Sells the item to the Guest who won, adds it to their guestBill and prints the info.
     */
    public void sell() {
        if(available) {
            System.out.println(itemName + " SOLD to " + highestBidder.getName() + " for $" + currentPrice);
            System.out.println();
            highestBidder.makePurchase(itemName + " (Auction)", currentPrice);
            available = false;
        }
    }
}
