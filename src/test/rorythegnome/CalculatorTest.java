package test.rorythegnome;

import main.rorythegnome.Calculator;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class CalculatorTest {

    @Test
    void testAdd() {
        assertEquals(3, Calculator.calc(1,'+',2),0.001);
    }

    @Test
    void testSub() {
        assertEquals(-1, Calculator.calc(1,'-',2),0.001);
    }

    @Test
    void testMul() {
        assertEquals(2, Calculator.calc(1,'*',2),0.001);
    }

    @Test
    void testDiv() {
        assertEquals(0.5, Calculator.calc(1,'/',2),0.001);
    }

    @Test
    void testDivByZero() {
        Exception ex=assertThrows(ArithmeticException.class, () -> {Calculator.calc(1,'/',0);});
        assertEquals("Division by zero isnt allowed!",ex.getMessage());
    }

    @Test
    void testIlligalOp() {
        Exception ex=assertThrows(IllegalArgumentException.class, () -> {Calculator.calc(1,'s',0);});
        assertEquals("Invalid operation",ex.getMessage());
    }


}
