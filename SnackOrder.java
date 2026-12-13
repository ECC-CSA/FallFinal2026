public class SnackOrder {
    // TODO 1: Declare two private instance variables:
    // a CosmicSnack called snack and an int called quantity.

    // TODO 2: Complete this constructor so that it stores both arguments in
    // the corresponding instance variables.
    public SnackOrder(CosmicSnack snack, int quantity) {
    }

    // TODO 3: Return this order's snack.
    public CosmicSnack getSnack() {
        throw new UnsupportedOperationException("TODO 3");
    }

    // TODO 4: Return this order's current quantity.
    public int getQuantity() {
        throw new UnsupportedOperationException("TODO 4");
    }

    // TODO 5: Increase this order's quantity by amount using +=.
    public void addSnacks(int amount) {
    }

    // TODO 6: Return the current quantity multiplied by the snack's price.
    // Call a method on the snack object to get its price.
    public int getTotalCost() {
        throw new UnsupportedOperationException("TODO 6");
    }

    // TODO 7: Return the total after a percentage discount without changing
    // the order. For example, 10.0 means a 10% discount. Use getTotalCost()
    // and calculate total times (100.0 minus percent), divided by 100.0.
    public double getDiscountedTotal(double percent) {
        throw new UnsupportedOperationException("TODO 7");
    }
}
