package shop;

public class Order {
    private Product product;
    private double delivery;
    private boolean paid;

    public Order() {
        this(new Product(), 0, false);
    }

    public Order(Product product, double delivery, boolean paid) {
        this.setProduct(product);
        this.setDelivery(delivery);
        this.setPaid(paid);
    }

    public Product getProduct() {
        return this.product;
    }

    public void setProduct(Product product) {
        this.product = product;
    }

    public double getDelivery() {
        return this.delivery;
    }

    public void setDelivery(double delivery) {
        if (delivery >= 0) {
            this.delivery = delivery;
        }
    }

    public boolean isPaid() {
        return this.paid;
    }

    public void setPaid(boolean paid) {
        this.paid = paid;
    }

    // Заказ содержит один предмет мебели.
    public double getTotal() {
        return this.product.getPrice() + this.delivery;
    }

    public void markPaid() {
        this.paid = true;
    }
}
