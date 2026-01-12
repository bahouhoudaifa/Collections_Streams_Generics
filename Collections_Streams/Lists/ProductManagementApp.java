import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class ProductManagementApp {
    public static void main(String[] args) {
        List<Product> products = new ArrayList<>();
        Scanner scanner = new Scanner(System.in);

        products.add(new Product(1, "Laptop", 12000));
        products.add(new Product(2, "Smartphone", 5000));
        products.add(new Product(3, "Tablet", 3000));

        products.remove(1);

        System.out.println("Product list :");
        for (Product p : products) {
            System.out.println(p);
        }

        products.set(0, new Product(1, "Laptop Gamer", 15000));

        System.out.println("Enter the name of the product you are looking for :");
        String searchName = scanner.nextLine();

        products.stream()
                .filter(p -> p.getName().equalsIgnoreCase(searchName))
                .findFirst()
                .ifPresentOrElse(
                        p -> System.out.println("Product found : " + p),
                        () -> System.out.println("Product not found.")
                );
    }
}
