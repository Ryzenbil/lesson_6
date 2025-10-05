    public class Main {
        public static void main(String[] args) {
            Basket basket = new Basket();
            basket.add("banana", 70, 3, 70);
            basket.add("Tomato", 50, 10, 60);
            basket.add("Pineapple", 600, 1, 470);

            Basket basket2 = new Basket();
            basket2.add("apple", 65, 5, 80);
            System.out.println(basket.getTotalPrice());
            System.out.println(basket.getTotalProductsCount());
            System.out.println(basket.getAverageProductPrice());
            System.out.println(basket.getAverageBasketPrice());
        }
    }
