// These are the 3 things a user can do to the machine.
// Every state handles them its own way, so the machine just passes the call to its current state.
public interface StateOfVendingMachine {
    void selectSnack(VendingMachine machine, String snackName);

    void insertMoney(VendingMachine machine, double amount);

    void dispenseSnack(VendingMachine machine);
}
