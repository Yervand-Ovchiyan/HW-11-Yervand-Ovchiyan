import java.util.List;

public class VendingMachineDriver {
    public static void main(String[] args) {
        Snack coke = new Snack("Coke", 1.50, 5);
        Snack pepsi = new Snack("Pepsi", 1.50, 5);
        Snack cheetos = new Snack("Cheetos", 1.25, 5);
        Snack doritos = new Snack("Doritos", 1.25, 5);
        Snack kitKat = new Snack("KitKat", 1.00, 5);
        Snack snickers = new Snack("Snickers", 1.00, 1);

        // chain order: Coke, Pepsi, Cheetos, Doritos, KitKat, Snickers
        SnackDispenseHandler cokeHandler = new SnackDispenseHandler(coke);
        cokeHandler.setNext(new SnackDispenseHandler(pepsi))
                .setNext(new SnackDispenseHandler(cheetos))
                .setNext(new SnackDispenseHandler(doritos))
                .setNext(new SnackDispenseHandler(kitKat))
                .setNext(new SnackDispenseHandler(snickers));

        VendingMachine machine = new VendingMachine(
                List.of(coke, pepsi, cheetos, doritos, kitKat, snickers), cokeHandler);

        System.out.println("1) Buy a Coke with exact money");
        machine.selectSnack("Coke");
        machine.insertMoney(1.50);
        machine.dispenseSnack();

        System.out.println("\n2) Buy Doritos, paying in two parts and getting change");
        machine.selectSnack("Doritos");
        machine.insertMoney(1.00);
        machine.insertMoney(1.00);
        machine.dispenseSnack();

        System.out.println("\n3) Buy the last Snickers, quantity hits 0");
        machine.selectSnack("Snickers");
        machine.insertMoney(1.00);
        machine.dispenseSnack();

        System.out.println("\n4) Try to buy Snickers again, sold out so money comes back");
        machine.selectSnack("Snickers");
        machine.insertMoney(1.00);
        machine.dispenseSnack();

        System.out.println("\nStock left:");
        for (Snack snack : machine.getSnacks()) {
            System.out.println(snack.getName() + ": " + snack.getQuantity());
        }
    }
}
