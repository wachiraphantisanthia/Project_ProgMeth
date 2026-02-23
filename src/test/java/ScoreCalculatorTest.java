import org.junit.jupiter.api.Test;
import util.ScoreCalculator;

import static org.junit.jupiter.api.Assertions.*;

class ScoreCalculatorTest {

    @Test
    void testCalculate() {
        ScoreCalculator sc = new ScoreCalculator();
        assertEquals(100, sc.calculate(10));
    }
}