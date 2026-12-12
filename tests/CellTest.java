
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.util.Map;
import java.util.NoSuchElementException;

import org.junit.jupiter.api.function.Executable;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import classes.warehouse.*;

public class CellTest {
    static int BASE_CELL_CAPACITY = 20;

    private Product prod;
    private Cell cell;

    @BeforeEach
    void setUp() {
        prod = new Product("1", "product", "ed", 1);
        cell = new Cell("a", BASE_CELL_CAPACITY);
    }
    
    @DisplayName("проверка расчета свободного места в ячейке")
    @Test
    void testFreeSpace1() {
        int freeSpace = cell.freeSpace();
        assertEquals(BASE_CELL_CAPACITY, freeSpace);
    }

    @DisplayName("проверка расчета свободного места в ячейке при добавлении нового продукта в ячейку")
    @Test
    void testFreeSpace2() {
        cell.put(prod, 5);
        int freeSpace = cell.freeSpace();
        assertEquals(BASE_CELL_CAPACITY - 5, freeSpace);
    }

    @DisplayName("проверка расчета свободного места в ячейке при убирании продукта из ячейки")
    @Test
    void testFreeSpace3() {
        cell.put(prod, 10);
        cell.take(prod, 3);
        int freeSpace = cell.freeSpace();
        assertEquals(BASE_CELL_CAPACITY - 7, freeSpace);
    }


    @DisplayName("проверка добавления в ячейку продуктов")
    @Test
    void testPut1() {
        cell.put(prod, 10);
        StockItem item = cell.getItems().get(prod);
        int itemQTY = item.getQuantity();
        assertEquals(10, itemQTY);
    }

    @DisplayName("проверка добавления в ячейку продуктов > вместимости")
    @Test
    void testPut2() {
        Executable temp = () ->cell.put(prod, BASE_CELL_CAPACITY + 10); 
        IllegalStateException exception = assertThrows(IllegalStateException.class, temp);
        assertEquals("недостаточно свободного места в ячейке", exception.getMessage());
    }

    @DisplayName("проверка добавления в ячейку продуктов < 0")
    @Test
    void testPut3() {
        Executable temp = () ->cell.put(prod, -1); 
        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class, temp);
        assertEquals("значение колличества объектов для складывания в ячейку должно быть >0", exception.getMessage());
    }

    @DisplayName("проверка добавления в ячейку продуктов если там уже есть такой продукт")
    @Test
    void testPut4() {
        cell.put(prod, 1);
        StockItem item = cell.getItems().get(prod);
        cell.put(prod, 2);
        int itemQTY = item.getQuantity();
        assertEquals(3, itemQTY);
    }

    @DisplayName("проверка изъятия из ячейки продуктов")
    @Test
    void testTake1() {
        cell.put(prod, 10);
        StockItem item = cell.getItems().get(prod);
        cell.take(prod, 4);
        int itemQTY = item.getQuantity();
        assertEquals(6, itemQTY);
    }

    @DisplayName("проверка изъятия из ячейки продуктов ровно стольких сколько там лежало")
    @Test
    void testTake2() {
        cell.put(prod, 10);
        cell.take(prod, 10);
        Map<Product ,StockItem> items = cell.getItems();
        assertFalse(items.containsKey(prod));
    }

    @DisplayName("проверка изъятия из ячейки продуктов больше чем там лежит")
    @Test
    void testTake3() {
        cell.put(prod, 10);
        Executable temp = () ->cell.take(prod, 100);
        IllegalStateException exception = assertThrows(IllegalStateException.class, temp);
        assertEquals("недостаточно объектов в ячейке", exception.getMessage());
    }

    @DisplayName("проверка изъятия из ячейки продуктов больше чем там лежит")
    @Test
    void testTake4() {
        cell.put(prod, 10);
        Executable temp = () ->cell.take(prod, -1);
        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class, temp);
        assertEquals("значение колличества не может быть <0", exception.getMessage());
    }

    @DisplayName("проверка изъятия из ячейки продукта которого в ней не лежит")
    @Test
    void testTake5() {
        Executable temp = () ->cell.take(prod, 10);
        NoSuchElementException exception = assertThrows(NoSuchElementException.class, temp);
        assertEquals("такого продукта в ячейке нет", exception.getMessage());
    }

    @DisplayName("проверка установки вместимости")
    @Test
    void TestsetCapacity1() {
        cell.setCapacity(BASE_CELL_CAPACITY+10);
        int capacity = cell.getCapacity();
        assertEquals(BASE_CELL_CAPACITY+10, capacity);
    }
    @DisplayName("проверка установки отрицательной вместимости")
    @Test
    void TestsetCapacity2() {
        Executable temp = () ->cell.setCapacity(-1);
        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class, temp);
        assertEquals("вместимость ячейки не может быть меньше 0", exception.getMessage());
    }
}
