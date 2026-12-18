import lombok.Getter;
import lombok.Setter;

import java.util.ArrayList;
import java.util.List;

@Getter // геттери для id, products, totalPrice, status (статичне поле nextId Lombok пропускає)
public class Order {
    private static int nextId = 1;   // Лічильник номерів замовлень

    private int id;                  // Номер замовлення
    private List<Product> products;  // Список товарів у замовленні
    private double totalPrice;       // Загальна вартість замовлення
    @Setter
    private String status;           // Статус замовлення (єдине поле з сеттером)

    // Конструктор
    public Order(Cart cart) {
        this.id = nextId++;
        this.products = new ArrayList<>(cart.getProducts()); // Копіювання товарів з кошика
        this.totalPrice = cart.getTotalPrice();
        this.status = "Нове"; // Стандартний статус при створенні замовлення
    }

    // Метод для виведення інформації про замовлення
    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder("Замовлення №" + id + ":\n");
        for (Product product : products) {
            sb.append(product.toString()).append("\n");
        }
        sb.append("Загальна вартість: ").append(totalPrice).append("\n");
        sb.append("Статус: ").append(status);
        return sb.toString();
    }
}
