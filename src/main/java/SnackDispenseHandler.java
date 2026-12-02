// One handler per snack. If the request is not for my snack, I pass it to the next handler.
// If it is my snack, I check quantity and money, then dispense or give the money back.
public class SnackDispenseHandler {
    private Snack snack;
    private SnackDispenseHandler next;

    public SnackDispenseHandler(Snack snack) {
        this.snack = snack;
    }

    // returns the next handler so the driver can link the whole chain in one line
    public SnackDispenseHandler setNext(SnackDispenseHandler next) {
        this.next = next;
        return next;
    }

    public boolean dispense(String snackName, double money) {
        if (!snack.getName().equals(snackName)) {
            if (next == null) {
                System.out.printf("No handler for %s. Returning $%.2f%n", snackName, money);
                return false;
            }
            return next.dispense(snackName, money);
        }

        if (snack.getQuantity() == 0) {
            System.out.printf("%s is sold out. Returning $%.2f%n", snackName, money);
            return false;
        }
        if (money < snack.getPrice()) {
            System.out.printf("Not enough money for %s. Returning $%.2f%n", snackName, money);
            return false;
        }

        snack.setQuantity(snack.getQuantity() - 1);
        System.out.printf("Here is your %s. Change: $%.2f (%d left)%n",
                snackName, money - snack.getPrice(), snack.getQuantity());
        return true;
    }
}
