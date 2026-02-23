import org.junit.jupiter.api.Test;
import util.CalorieCalculator;

import static org.junit.jupiter.api.Assertions.*;

class CalorieCalculatorTest {

    @Test
    void testCalculate() {
        CalorieCalculator c = new CalorieCalculator();
        assertEquals(25, c.calculate(5,10));
    }
}