public class Basket {

    private static int count = 0;
    private String items = "";
    private static double totalPrice = 0;
    private int limit;
    private double totalWeight = 0;
    private static double totalProductsCount = 0;


public Basket() {
    increaseCount(1);
    items = "Список товаров:";
    this.limit = 1000000;
}

    private void increaseCount(int count) {
    this.count += count;
    }
    public Basket(int limit) {
    this();
    this.limit = limit;
}

public Basket(String items, int totalPrice) {
    this();
    this.items = this.items + items;
    this.totalPrice = totalPrice;
}

public static int getCount() {
    return count;
}

public static double getAverageProductPrice() {
    double averageProductPrice = totalPrice / totalProductsCount;
    return averageProductPrice;
}

public static double getAverageBasketPrice() {
     double averageBasketPrice = totalPrice / count;
     return averageBasketPrice;
}

public void add(String name, int price) {
    add(name, price, 1);
}

public void add(String name, int price, int count) {
    add(name, price, count, 1);
}

public void add(String name, int price, int count, double weight){
boolean error = false;
        if (contains(name)) {
error = true;
        }

        if (totalPrice + count * price >= limit) {
error = true;
        }

        if (error) {
        System.out.println("Error occured :(");
            return;
                    }

        items = items + "\n" + name + " - " +
                count + " шт. - " + price;
        totalPrice = totalPrice + count * price;
        totalWeight = totalWeight + weight * count;
        totalProductsCount = totalProductsCount + count;
    }

public void clear() {
    items = "";
    totalPrice = 0;
}

public double getTotalProductsCount() {
    return totalProductsCount;
}

public double getTotalPrice() {
    return totalPrice;
}

public boolean contains(String name) {
    return items.contains(name);
}

public void print(String title) {
    System.out.println(title);
    if (items.isEmpty()) {
        System.out.println("Корзина пуста");
    } else {
        System.out.println(items);
    }
  }
}

