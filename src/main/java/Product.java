import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
public class Product {
    private int id;               // Унікальний ідентифікатор товару
    private String name;          // Назва товару
    private double price;         // Ціна товару
    private String description;   // Опис товару
    private Category category;    // Категорія товару

    // Власний toString() залишено, щоб формат виводу не змінився
    @Override
    public String toString() {
        return "Товар{" +
                "id=" + id +
                ", назва='" + name + '\'' +
                ", ціна=" + price +
                ", опис='" + description + '\'' +
                ", категорія='" + (category != null ? category.getName() : "—") + '\'' +
                '}';
    }
}
