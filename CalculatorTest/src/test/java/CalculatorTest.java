import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class CalculatorTest {

    Calculator calc = new Calculator();
    @Test
    public void testAddNumbers() {
        assertEquals(5, calc.add_numbers(2, 3)); 
        assertEquals(-1, calc.add_numbers(4, -5)); 
        assertEquals(-7, calc.add_numbers(-3, -4)); 
        assertEquals(5, calc.add_numbers(5, 0)); 
    }

    @Test
    public void testIsEven() {
        assertTrue(calc.is_even(4));
        assertTrue(calc.is_even(10));
        assertTrue(calc.is_even(0)); 
        
        assertFalse(calc.is_even(3)); 
        assertFalse(calc.is_even(7)); 
        assertFalse(calc.is_even(-1)); 
        
        assertTrue(calc.is_even(1000000));
    }

    @Test
    public void testCelsiusToFahrenheit() {
        assertEquals(32.0, calc.celsius_to_fahrenheit(0), 0.001);
        assertEquals(212.0, calc.celsius_to_fahrenheit(100), 0.001);
        assertEquals(14.0, calc.celsius_to_fahrenheit(-10), 0.001);
        assertEquals(18032.0, calc.celsius_to_fahrenheit(10000), 0.001); 
    }

    @Test
    public void testFactorial() {
        assertEquals(1, calc.factorial(0)); 
        assertEquals(1, calc.factorial(1)); 
        assertEquals(2, calc.factorial(2));
        
        assertEquals(3628800, calc.factorial(10)); 
        
        assertThrows(IllegalArgumentException.class, () -> {
            calc.factorial(-5);
        });
    }

    @Test
    public void testIsPrime() {
        assertTrue(calc.is_prime(2));
        assertTrue(calc.is_prime(3)); 
        assertTrue(calc.is_prime(5)); 
        assertTrue(calc.is_prime(7)); 
        
        assertFalse(calc.is_prime(4)); 
        assertFalse(calc.is_prime(6)); 
        assertFalse(calc.is_prime(8)); 
        assertFalse(calc.is_prime(9)); 
        
        assertFalse(calc.is_prime(1)); 
        assertFalse(calc.is_prime(0)); 
        assertFalse(calc.is_prime(-5)); 
        
        assertTrue(calc.is_prime(7919)); 
    }
}