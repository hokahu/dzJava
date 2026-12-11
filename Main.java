import classes.warehouse.*;

public class Main {
    public static void main(String[] args) {
        Product socksWool = new Product("1", "шерстяные носки", "шт", 300);
        System.out.println(socksWool);

        Product socksCotton = new Product("2", "хлопковые носки", "шт", 200);
        System.out.println(socksCotton);

        Cell cellA = new Cell("A", 100);
        System.out.println(cellA);
        System.out.println(cellA.freeSpace());


        cellA.put(socksWool, 20);
        cellA.put(socksCotton, 30);
        System.out.println(cellA);
        System.out.println(cellA.freeSpace());


        cellA.take(socksCotton, 10);
        System.out.println(cellA);
        System.out.println(cellA.freeSpace());
    }
}