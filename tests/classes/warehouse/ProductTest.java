package classes.warehouse;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import org.junit.jupiter.api.function.Executable;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

public class ProductTest {
    private Product prod;
    @BeforeEach
    void setUp() {
        prod = new Product("1", "product", "ed", 1);
    }

    @DisplayName("проверка изменения цены продукта")
    @Test
    void testSetPrice1() {
        prod.setPrice(10);
        double price = prod.getPrice();
        assertEquals(10, price);
    }
    @DisplayName("проверка изменения цены продукта при задавании отрицательной цены")
    @Test
    void testSetPrice2() {
        Executable temp = () -> prod.setPrice(-100); 
        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class, temp);
        assertEquals("цена не может быть меньше 0", exception.getMessage());
    }
}
