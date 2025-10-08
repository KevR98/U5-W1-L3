package kevinramil.U5_W1_L3;

import kevinramil.U5_W1_L3.entities.Drink;
import kevinramil.U5_W1_L3.entities.Order;
import kevinramil.U5_W1_L3.entities.Table;
import kevinramil.U5_W1_L3.entities.Topping;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

import static org.junit.jupiter.api.Assertions.assertEquals;

@SpringBootTest
class Esercizio30102023ApplicationTests {

    // TEST 1
    @Test
    public void testToppingKcalSalamiBean() {
        Topping topping = new Topping("Salami", 86, 0.99);
        assertEquals(86, topping.getCalories());
    }

    // TEST 2
    @Test
    public void testSetterToppings() {
        Topping setTopping = new Topping("Brie", 600, 1.50);
        setTopping.setName("Brie");
        assertEquals("Brie", setTopping.getName());
    }

    // TEST 3
    @Test
    public void testTotale() {
        Topping topping = new Topping("Mozzarella", 100, 1.50);
        Drink drink = new Drink("Acqua", 0, 1.50);
        Table table = new Table(1, 4, true, 2.0);


        Order sumTotale = new Order(1, table);
        sumTotale.addItem(topping);
        sumTotale.addItem(drink);
        assertEquals(5.00, sumTotale.getTotal());
    }

    // TEST 4


    // TEST 5
}
