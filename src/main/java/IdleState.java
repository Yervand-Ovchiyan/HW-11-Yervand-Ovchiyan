// The machine starts here. Only selecting a snack does something.
public class IdleState implements StateOfVendingMachine {

    @Override
    public void selectSnack(VendingMachine machine, String snackName) {
        Snack snack = machine.findSnack(snackName);
        if (snack == null) {
            System.out.println("We don't sell " + snackName + ".");
            return;
        }
        machine.setSelectedSnack(snack);
        System.out.printf("You picked %s. Price is $%.2f%n", snack.getName(), snack.getPrice());
        machine.setState(new WaitingForMoneyState());
    }

    @Override
    public void insertMoney(VendingMachine machine, double amount) {
        System.out.printf("Pick a snack first. Returning $%.2f%n", amount);
    }

    @Override
    public void dispenseSnack(VendingMachine machine) {
        System.out.println("Pick a snack first.");
    }

    @Override
    public String toString() {
        return "Idle";
    }
}
