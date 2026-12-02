import static org.junit.jupiter.api.Assertions.*;

import java.util.List;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class VendingMachineTest {
    private Snack kitKat;
    private Snack snickers;
    private VendingMachine machine;

    @BeforeEach
    public void setUp() {
        kitKat = new Snack("KitKat", 1.00, 3);
        snickers = new Snack("Snickers", 1.00, 1);
        SnackDispenseHandler chain = new SnackDispenseHandler(kitKat);
        chain.setNext(new SnackDispenseHandler(snickers));
        machine = new VendingMachine(List.of(kitKat, snickers), chain);
    }

    @Test
    public void buyingSnackLowersQuantityAndClearsMoney() {
        machine.selectSnack("KitKat");
        machine.insertMoney(2.00);
        machine.dispenseSnack();
        assertEquals(2, kitKat.getQuantity());
        assertEquals(0, machine.getInsertedMoney(), 0.001);
    }

    @Test
    public void snickersHitsZeroThenIsSoldOut() {
        machine.selectSnack("Snickers");
        machine.insertMoney(1.00);
        machine.dispenseSnack();
        assertEquals(0, snickers.getQuantity());

        machine.selectSnack("Snickers");
        machine.insertMoney(1.00);
        machine.dispenseSnack();
        assertEquals(0, snickers.getQuantity());
        assertTrue(machine.getState() instanceof IdleState);
    }

    @Test
    public void unknownSnackStaysIdle() {
        machine.selectSnack("Skittles");
        assertTrue(machine.getState() instanceof IdleState);
        assertNull(machine.getSelectedSnack());
    }

    @Test
    public void moneyBeforePickingSnackIsNotKept() {
        machine.insertMoney(1.00);
        assertEquals(0, machine.getInsertedMoney(), 0.001);
        assertTrue(machine.getState() instanceof IdleState);
    }
}
