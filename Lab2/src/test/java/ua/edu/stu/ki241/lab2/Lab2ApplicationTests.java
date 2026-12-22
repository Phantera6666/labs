
package ua.edu.stu.ki241.lab2;

import static org.junit.jupiter.api.Assertions.assertEquals;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
class Lab2ApplicationTests {

    private final CalculatorService calculatorService =
            new CalculatorService();

    @Test
    void testSuccessfulCalculation() {
        assertEquals(2.0, calculatorService.calculate("1+1"), 0.001);
    }

    // @Test
    // void testFailedCalculation() {
    //     assertEquals(2.0, calculatorService.calculate("5-1"), 0.001);
    // }
}
