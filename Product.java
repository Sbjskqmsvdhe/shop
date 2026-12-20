package shop;

public class Product {
    private String name;
    private double price;
    private int stock;
    private static int count = 0;  // Один счётчик для всех товаров

    public Product() {
        this("Товар", 0, 0);
    }

    public Product(String name, double price, int stock) {
        this.setName(name);
        this.setPrice(price);
        this.setStock(stock);
        count++;
    }

    public String getName() {
        return this.name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public double getPrice() {
        return this.price;
    }

    public void setPrice(double price) {
        if (price >= 0) {
            this.price = price;
        }
    }

    public int getStock() {
        return this.stock;
    }

    public void setStock(int stock) {
        if (stock >= 0) {
            this.stock = stock;
        }
    }

    public boolean hasStock() {
        return this.stock > 0;
    }

    public void sellOne() {
        if (hasStock()) {
            this.stock--;
        }
    }

    public static int getCount() {
        return count;
    }
}
