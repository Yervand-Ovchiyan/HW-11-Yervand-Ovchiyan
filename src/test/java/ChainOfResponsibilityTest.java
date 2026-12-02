import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class ChainOfResponsibilityTest {
    private Snack coke;
    private Snack snickers;
    private SnackDispenseHandler chain;

    @BeforeEach
    public void setUp() {
        coke = new Snack("Coke", 1.50, 2);
        snickers = new Snack("Snickers", 1.00, 1);
        chain = new SnackDispenseHandler(coke);
        chain.setNext(new SnackDispenseHandler(new Snack("Pepsi", 1.50, 2)))
                .setNext(new SnackDispenseHandler(snickers));
    }

    @Test
    public void firstHandlerDispensesItsSnack() {
        assertTrue(chain.dispense("Coke", 1.50));
        assertEquals(1, coke.getQuantity());
    }

    @Test
    public void requestIsPassedDownToLastHandler() {
        assertTrue(chain.dispense("Snickers", 1.00));
        assertEquals(0, snickers.getQuantity());
    }

    @Test
    public void soldOutSnackIsNotDispensed() {
        chain.dispense("Snickers", 1.00);
        assertFalse(chain.dispense("Snickers", 1.00));
        assertEquals(0, snickers.getQuantity());
    }

    @Test
    public void notEnoughMoneyIsNotDispensed() {
        assertFalse(chain.dispense("Coke", 1.00));
        assertEquals(2, coke.getQuantity());
    }
}
