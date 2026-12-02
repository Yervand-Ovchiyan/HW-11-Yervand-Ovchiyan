import static org.junit.jupiter.api.Assertions.*;

import java.util.List;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class StateTest {
    private VendingMachine machine;

    @BeforeEach
    public void setUp() {
        Snack coke = new Snack("Coke", 1.50, 5);
        machine = new VendingMachine(List.of(coke), new SnackDispenseHandler(coke));
    }

    @Test
    public void startsInIdle() {
        assertTrue(machine.getState() instanceof IdleState);
    }

    @Test
    public void selectingSnackMovesToWaitingForMoney() {
        machine.selectSnack("Coke");
        assertTrue(machine.getState() instanceof WaitingForMoneyState);
    }

    @Test
    public void notEnoughMoneyKeepsWaiting() {
        machine.selectSnack("Coke");
        machine.insertMoney(1.00);
        assertTrue(machine.getState() instanceof WaitingForMoneyState);
    }

    @Test
    public void enoughMoneyMovesToDispensingThenBackToIdle() {
        machine.selectSnack("Coke");
        machine.insertMoney(1.50);
        assertTrue(machine.getState() instanceof DispensingSnackState);

        machine.dispenseSnack();
        assertTrue(machine.getState() instanceof IdleState);
    }
}
