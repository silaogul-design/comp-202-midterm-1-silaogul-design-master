package q3;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

public class CoffeeTest {

    @Test
    void testFactoryCreatesEspresso() {
        Coffee c = CoffeeFactory.createCoffee("ESPRESSO");
        assertEquals("Espresso", c.getDescription());
    }

    @Test
    void testFactoryInvalidType() {
        assertThrows(IllegalArgumentException.class, () -> {
            CoffeeFactory.createCoffee("MOCHA");
        });
    }

    @Test
    void testMilkDecorator() {
        Coffee c = new MilkDecorator(
                CoffeeFactory.createCoffee("LATTE"));
        assertEquals("Latte, Milk", c.getDescription());
    }

    @Test
    void testMultipleDecorators() {
        Coffee c = CoffeeFactory.createCoffee("CAPPUCCINO");
        c = new MilkDecorator(c);
        c = new CaramelDecorator(c);
        c = new WhippedCreamDecorator(c);

        assertEquals(
                "Cappuccino, Milk, Caramel, WhippedCream",
                c.getDescription()
        );
    }

    @Test
    void testOrderMatters() {
        Coffee c1 = new MilkDecorator(
                new CaramelDecorator(
                        CoffeeFactory.createCoffee("ESPRESSO")));

        Coffee c2 = new CaramelDecorator(
                new MilkDecorator(
                        CoffeeFactory.createCoffee("ESPRESSO")));

        assertNotEquals(c1.getDescription(), c2.getDescription());
    }
}
