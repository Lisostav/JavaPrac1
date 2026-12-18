import lombok.NoArgsConstructor;

import java.util.ArrayList;
import java.util.List;

@NoArgsConstructor
public class Cart {
    private final List<Product> products = new ArrayList<>(); // Список товарів у кошику

    // Метод для додавання товару до кошика
    public void addProduct(Product product) {
        products.add(product);
    }

    // Метод для видалення товару з кошика (за об'єктом)
    public void removeProduct(Product product) {
        products.remove(product);
    }

    // [Самостійна робота] Видалення товару з кошика за ID.
    // Видаляє одну позицію (якщо товар додано кілька разів). Повертає true, якщо товар знайдено.
    public boolean removeProductById(int id) {
        for (int i = 0; i < products.size(); i++) {
            if (products.get(i).getId() == id) {
                products.remove(i);
                return true;
            }
        }
        return false;
    }

    // Отримання копії списку товарів (власний геттер, бо Lombok-геттер віддав би сам список)
    public List<Product> getProducts() {
        return new ArrayList<>(products);
    }

    // Очищення кошика після оформлення замовлення
    public void clear() {
        products.clear();
    }

    // Метод для отримання загальної вартості товарів у кошику
    public double getTotalPrice() {
        double total = 0;
        for (Product product : products) {
            total += product.getPrice();
        }
        return total;
    }

    // Метод для виведення інформації про всі товари у кошику
    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder("Кошик містить:\n");
        for (Product product : products) {
            sb.append(product.toString()).append("\n");
        }
        sb.append("Загальна вартість: ").append(getTotalPrice());
        return sb.toString();
    }
}
