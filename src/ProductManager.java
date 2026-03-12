
import java.util.ArrayList;
import java.util.Optional;

public class ProductManager {

    private ArrayList<Product> products = new ArrayList<>();

    // CREATE
    public void addProduct(Product p) throws InvalidProductException {

        boolean exists = products.stream()
                .anyMatch(product -> product.getId() == p.getId());

        if (exists) {
            throw new InvalidProductException("ID đã tồn tại!");
        }

        products.add(p);
    }

    public void displayProducts() {

        System.out.println("----------------------------------------------------------------");
        System.out.printf("%-5s %-15s %-10s %-10s %-10s\n",
                "ID", "Name", "Price", "Quantity", "Category");

        products.forEach(p -> {
            System.out.printf("%-5d %-15s %-10.2f %-10d %-10s\n",
                    p.getId(),
                    p.getName(),
                    p.getPrice(),
                    p.getQuantity(),
                    p.getCategory());
        });

        System.out.println("----------------------------------------------------------------");
    }

    public void updateQuantity(int id, int newQuantity) throws InvalidProductException {

        Optional<Product> optional = products.stream()
                .filter(p -> p.getId() == id)
                .findFirst();

        if (optional.isPresent()) {
            optional.get().setQuantity(newQuantity);
        } else {
            throw new InvalidProductException("Không tìm thấy sản phẩm!");
        }
    }

    public void deleteOutOfStock() {

        products.removeIf(p -> p.getQuantity() == 0);

        System.out.println("Đã xóa các sản phẩm hết hàng.");
    }
}