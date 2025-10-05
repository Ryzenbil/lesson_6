public class Basket {

    private static int count = 0;
    private String items = "";
    private int totalPrice = 0;
    private int limit;
    private double totalWeight = 0;

    public Basket() {
        increaseCount(1);
        items = "Список товаров:";
        this.limit = 1000000;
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


    private double basketCost;
    private int basketCount;

    private static double totalCost = 0;
    private static int totalCount = 0;

    public void addItem( String name, double price, int quantity) {
        basketCost += price * quantity;
        basketCount += quantity;
        addToTotals(price * quantity, quantity);
    }


    public static void addToTotals(double cost, int count) {
        totalCost += cost;
        totalCount += count;
    }

    public static double getAveragePrice() {
        if (totalCount == 0)
            return 0;
        return totalCost / totalCount;
    }



        public static int getCount() {
            return count;
        }

        public static void increaseCount(int count) {
            Basket.count = Basket.count + count;
        }

        public void add(String name, int price, int count, double weight) {
            totalWeight += weight * count;

            System.out.println("Name: " + name);
            System.out.println("Price: " + price);
            System.out.println("Count: " + count);
            System.out.println("Single item weight: " + weight);
            System.out.println("Total weight: " + totalWeight + " :)");
            System.out.println();
            addItem(name, price, count);
        }


        public void add(String name, int price) {
            add(name, price, 1);
        }

        public void add(String name, int price, int count) {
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
        }


        public void clear() {
            items = "";
            totalPrice = 0;
        }


        public double getTotalWeight() {
            return totalWeight;
        }


        public int getTotalPrice() {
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


