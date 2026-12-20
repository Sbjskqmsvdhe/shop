package shop;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // 1. Создаём три товара и выводим каталог.
        Product chair = new Product("Стул", 15000, 5);
        Product table = new Product("Стол", 40000, 3);
        Product sofa = new Product("Диван", 90000, 2);
        Product[] catalog = {chair, table, sofa};

        System.out.println("Всего товаров в каталоге: " + Product.getCount());
        for (int i = 0; i < catalog.length; i++) {
            Product item = catalog[i];
            System.out.println(item.getName() + " | " + item.getPrice()
                    + " тг | Остаток: " + item.getStock());
        }

        // 2. Создаём покупателя без аргументов и меняем его имя.
        Customer customer = new Customer();
        System.out.println("Имя до изменения: " + customer.getName());
        System.out.print("Введи своё имя: ");
        customer.setName(input.nextLine());
        customer.setBalance(20000);
        System.out.println("Покупатель: " + customer.getName() + ", " + customer.getCity());

        // 3. Покупаем один стул с доставкой.
        Order order = new Order(chair, 1000, false);
        System.out.println("Заказ: " + order.getProduct().getName());
        System.out.println("Доставка: " + order.getDelivery() + " тг");
        double total = order.getTotal();
        System.out.println("Итого: " + total + " тг");
        System.out.println("Баланс до покупки: " + customer.getBalance() + " тг");

        // 4. Проверяем наличие товара и денег.
        if (!chair.hasStock()) {
            System.out.println("Стулья закончились");
        } else if (!customer.canPay(total)) {
            System.out.println("Недостаточно денег");
        } else {
            customer.pay(total);
            chair.sellOne();
            order.markPaid();
        }

        System.out.println("Заказ оплачен: " + order.isPaid());
        System.out.println("Баланс после покупки: " + customer.getBalance() + " тг");
        System.out.println("Осталось стульев: " + chair.getStock());
        input.close();
    }
}
