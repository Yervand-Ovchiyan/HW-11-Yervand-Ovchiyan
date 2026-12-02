import java.util.List;

// The machine holds the snacks, the current state and the first handler in the chain.
// The 3 user actions just get passed to whatever state the machine is in right now.
public class VendingMachine {
    private StateOfVendingMachine state;
    private SnackDispenseHandler dispenser;
    private List<Snack> snacks;
    private Snack selectedSnack;
    private double insertedMoney;

    public VendingMachine(List<Snack> snacks, SnackDispenseHandler dispenser) {
        this.snacks = snacks;
        this.dispenser = dispenser;
        this.state = new IdleState();
    }

    public void selectSnack(String snackName) {
        state.selectSnack(this, snackName);
    }

    public void insertMoney(double amount) {
        state.insertMoney(this, amount);
    }

    public void dispenseSnack() {
        state.dispenseSnack(this);
    }

    public Snack findSnack(String name) {
        for (Snack snack : snacks) {
            if (snack.getName().equals(name)) {
                return snack;
            }
        }
        return null;
    }

    public void addMoney(double amount) {
        insertedMoney += amount;
    }

    // clears the selection and money after a sale or a refund
    public void reset() {
        selectedSnack = null;
        insertedMoney = 0;
    }

    public void setState(StateOfVendingMachine state) {
        this.state = state;
        System.out.println("  [State: " + state + "]");
    }

    public StateOfVendingMachine getState() {
        return state;
    }

    public SnackDispenseHandler getDispenser() {
        return dispenser;
    }

    public List<Snack> getSnacks() {
        return snacks;
    }

    public Snack getSelectedSnack() {
        return selectedSnack;
    }

    public void setSelectedSnack(Snack selectedSnack) {
        this.selectedSnack = selectedSnack;
    }

    public double getInsertedMoney() {
        return insertedMoney;
    }
}
