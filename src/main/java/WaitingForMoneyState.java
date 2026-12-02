// A snack is picked. The machine keeps taking money until it is enough for the price.
public class WaitingForMoneyState implements StateOfVendingMachine {

    @Override
    public void selectSnack(VendingMachine machine, String snackName) {
        System.out.println("You already picked " + machine.getSelectedSnack().getName() + ". Insert money.");
    }

    @Override
    public void insertMoney(VendingMachine machine, double amount) {
        machine.addMoney(amount);
        double price = machine.getSelectedSnack().getPrice();
        System.out.printf("Inserted $%.2f, total is $%.2f%n", amount, machine.getInsertedMoney());

        if (machine.getInsertedMoney() >= price) {
            machine.setState(new DispensingSnackState());
        } else {
            System.out.printf("Need $%.2f more%n", price - machine.getInsertedMoney());
        }
    }

    @Override
    public void dispenseSnack(VendingMachine machine) {
        System.out.println("Not enough money yet.");
    }

    @Override
    public String toString() {
        return "Waiting for Money";
    }
}
