package kevinramil.U5_W1_L3;

import kevinramil.U5_W1_L3.entities.Order;
import kevinramil.U5_W1_L3.entities.Topping;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class MyTest {


    // TEST 1
    @Test
    public void testToppingKcalSalamiBean() {
        Topping topping = new Topping("Salami", 86, 0.99);
        assertEquals(86, topping.getCalories());
    }

    // TEST 2
    public void testSetterToppings() {
        Topping setTopping = new Topping("Brie", 600, 1.50);
        setTopping.setName("Brie");
        assertEquals("Brie", setTopping.getName());
    }

    // TEST 3
    public void testTotale() {
        
        Order sumTotale = new Order();
        sumTotale.getTotal();
        assertEquals(5, sumTotale.getTotal());
    }

    // TEST 4


    // TEST 5
}
