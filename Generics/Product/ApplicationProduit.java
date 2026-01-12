import java.util.Scanner;

public class ApplicationProduit {
    public static void main(String[] args) {
        MetierProduitImpl metier = new MetierProduitImpl();
        Scanner scanner = new Scanner(System.in);
        int choix = 0;

        while (choix != 5) {
            System.out.println("\n--- MENU ---");
            System.out.println("1. Display list of products");
            System.out.println("2. Search product by ID");
            System.out.println("3. Add new product");
            System.out.println("4. Delete product by ID");
            System.out.println("5. Exit");
            System.out.print("Your choice: ");
            choix = scanner.nextInt();

            switch (choix) {
                case 1:
                    System.out.println("List :");
                    for (Product p : metier.getAll()) System.out.println(p);
                    break;
                case 2:
                    System.out.print("Enter ID to search: ");
                    long idSearch = scanner.nextLong();
                    Product p = metier.findById(idSearch);
                    if (p != null) System.out.println(p);
                    else System.out.println("Introuvable.");
                    break;
                case 3:
                    System.out.print("ID: "); long id = scanner.nextLong();
                    scanner.nextLine();
                    System.out.print("Name: "); String nom = scanner.nextLine();
                    System.out.print("Brand: "); String marque = scanner.nextLine();
                    System.out.print("Price: "); double prix = scanner.nextDouble();
                    System.out.print("Description: "); String desc = scanner.next();
                    System.out.print("Stock: "); int stock = scanner.nextInt();

                    metier.add(new Product(id, nom, marque, prix, desc, stock));
                    System.out.println("Product added successfully.");
                    break;
                case 4:
                    System.out.print("Enter ID to delete: ");
                    long idDel = scanner.nextLong();
                    metier.delete(idDel);
                    System.out.println("Product deleted.");
                    break;
                case 5:
                    System.out.println("Goodbye!");
                    break;
                default:
                    System.out.println("Invlid choice.");
            }
        }
    }
}