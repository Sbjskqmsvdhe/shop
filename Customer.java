package shop;

public class Customer {
    private String name;
    private String city;
    private double balance;

    public Customer() {
        this("Гость", "Шымкент", 0);
    }

    public Customer(String name, String city, double balance) {
        this.setName(name);
        this.setCity(city);
        this.setBalance(balance);
    }

    public String getName() {
        return this.name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getCity() {
        return this.city;
    }

    public void setCity(String city) {
        this.city = city;
    }

    public double getBalance() {
        return this.balance;
    }

    public void setBalance(double balance) {
        if (balance >= 0) {
            this.balance = balance;
        }
    }

    public boolean canPay(double amount) {
        return amount >= 0 && this.balance >= amount;
    }

    public void pay(double amount) {
        if (canPay(amount)) {
            this.balance = this.balance - amount;
        }
    }
}
