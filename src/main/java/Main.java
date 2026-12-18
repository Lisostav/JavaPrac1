import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        
        Scanner scanner = new Scanner(System.in, StandardCharsets.UTF_8);

        // Створення категорій
        Category electronics = new Category(1, "Електроніка");
        Category smartphones = new Category(2, "Смартфони");
        Category accessories = new Category(3, "Аксесуари");

        // Створення товарів з вказівкою категорії
        Product product1 = new Product(1, "Ноутбук", 19999.99,
                "Високопродуктивний ноутбук для роботи та ігор", electronics);
        Product product2 = new Product(2, "Смартфон", 12999.50,
                "Смартфон з великим екраном та високою автономністю", smartphones);
        Product product3 = new Product(3, "Навушники", 2499.00,
                "Бездротові навушники з шумозаглушенням", accessories);

        // Каталог товарів
        List<Product> catalog = new ArrayList<>();
        catalog.add(product1);
        catalog.add(product2);
        catalog.add(product3);

        Cart cart = new Cart();

        // [Самостійна робота] Історія замовлень користувача
        List<Order> orderHistory = new ArrayList<>();

        while (true) {
            System.out.println("\nВиберіть опцію:");
            System.out.println("1 - Переглянути список товарів");
            System.out.println("2 - Додати товар до кошика");
            System.out.println("3 - Переглянути кошик");
            System.out.println("4 - Зробити замовлення");
            System.out.println("5 - Видалити товар з кошика");
            System.out.println("6 - Історія замовлень");
            System.out.println("7 - Пошук товарів");
            System.out.println("0 - Вийти");

            int choice = readInt(scanner);

            switch (choice) {
                case 1:
                    for (Product p : catalog) {
                        System.out.println(p);
                    }
                    break;

                case 2:
                    System.out.println("Введіть ID товару для додавання до кошика:");
                    Product toAdd = findById(catalog, readInt(scanner));
                    if (toAdd != null) {
                        cart.addProduct(toAdd);
                        System.out.println("Додано: " + toAdd.getName());
                    } else {
                        System.out.println("Товар з таким ID не знайдено");
                    }
                    break;

                case 3:
                    System.out.println(cart);
                    break;

                case 4:
                    if (cart.getProducts().isEmpty()) {
                        System.out.println("Кошик порожній. Додайте товари перед оформленням замовлення.");
                    } else {
                        Order order = new Order(cart);
                        orderHistory.add(order); // Зберігаємо замовлення в історію
                        System.out.println("Замовлення оформлено:");
                        System.out.println(order);
                        cart.clear();
                    }
                    break;

                case 5: // Видалення товару з кошика
                    if (cart.getProducts().isEmpty()) {
                        System.out.println("Кошик порожній, видаляти нічого.");
                    } else {
                        System.out.println(cart);
                        System.out.println("Введіть ID товару для видалення з кошика:");
                        int removeId = readInt(scanner);
                        if (cart.removeProductById(removeId)) {
                            System.out.println("Товар видалено з кошика.");
                        } else {
                            System.out.println("Товару з таким ID немає в кошику.");
                        }
                    }
                    break;

                case 6: // Історія замовлень
                    if (orderHistory.isEmpty()) {
                        System.out.println("Історія замовлень порожня.");
                    } else {
                        System.out.println("Історія замовлень (" + orderHistory.size() + "):");
                        for (Order o : orderHistory) {
                            System.out.println(o);
                            System.out.println("----------");
                        }
                    }
                    break;

                case 7: // Пошук за назвою або категорією
                    System.out.println("Введіть назву товару або категорії:");
                    String query = scanner.nextLine().trim();
                    List<Product> found = search(catalog, query);
                    if (found.isEmpty()) {
                        System.out.println("Нічого не знайдено за запитом \"" + query + "\".");
                    } else {
                        System.out.println("Знайдено товарів: " + found.size());
                        for (Product p : found) {
                            System.out.println(p);
                        }
                    }
                    break;

                case 0:
                    System.out.println("Дякуємо, що використовували наш магазин!");
                    return;

                default:
                    System.out.println("Невідома опція. Спробуйте ще раз.");
                    break;
            }
        }
    }

    // Пошук товару в каталозі за ID
    private static Product findById(List<Product> catalog, int id) {
        for (Product p : catalog) {
            if (p.getId() == id) {
                return p;
            }
        }
        return null;
    }

    // Пошук товарів за частиною назви товару або назви категорії (без урахування регістру)
    private static List<Product> search(List<Product> catalog, String query) {
        List<Product> result = new ArrayList<>();
        String q = query.toLowerCase();
        if (q.isEmpty()) {
            return result;
        }
        for (Product p : catalog) {
            boolean nameMatches = p.getName().toLowerCase().contains(q);
            boolean categoryMatches = p.getCategory() != null
                    && p.getCategory().getName().toLowerCase().contains(q);
            if (nameMatches || categoryMatches) {
                result.add(p);
            }
        }
        return result;
    }

    // Безпечне читання числа: не падає, якщо користувач ввів не число
    private static int readInt(Scanner scanner) {
        while (true) {
            String line = scanner.nextLine().trim();
            try {
                return Integer.parseInt(line);
            } catch (NumberFormatException e) {
                System.out.println("Будь ласка, введіть число:");
            }
        }
    }
}
