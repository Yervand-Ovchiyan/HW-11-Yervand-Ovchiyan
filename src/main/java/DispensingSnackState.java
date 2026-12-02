// Enough money is in. This state hands the request to the chain of handlers,
// then the machine clears the money and goes back to Idle for the next person.
public class DispensingSnackState implements StateOfVendingMachine {

    @Override
    public void selectSnack(VendingMachine machine, String snackName) {
        System.out.println("Busy, dispensing your snack first.");
    }

    @Override
    public void insertMoney(VendingMachine machine, double amount) {
        System.out.printf("Already have enough money. Returning $%.2f%n", amount);
    }

    @Override
    public void dispenseSnack(VendingMachine machine) {
        String name = machine.getSelectedSnack().getName();
        machine.getDispenser().dispense(name, machine.getInsertedMoney());
        machine.reset();
        machine.setState(new IdleState());
    }

    @Override
    public String toString() {
        return "Dispensing Snack";
    }
}
