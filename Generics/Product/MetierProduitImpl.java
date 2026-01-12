import java.util.ArrayList;
import java.util.List;

public class MetierProduitImpl implements IMetier<Product> {
    private List<Product> produits = new ArrayList<>();

    @Override
    public void add(Product o) {
        produits.add(o);
    }

    @Override
    public List<Product> getAll() {
        return produits;
    }

    @Override
    public Product findById(long id) {
        for (Product p : produits) {
            if (p.getId() == id) return p;
        }
        return null;
    }

    @Override
    public void delete(long id) {
        Product p = findById(id);
        if (p != null) {
            produits.remove(p);
        }
    }
}