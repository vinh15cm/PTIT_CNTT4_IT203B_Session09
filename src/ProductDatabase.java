import java.util.ArrayList;
import java.util.List;

public class ProductDatabase {
    private static ProductDatabase instance;
    private List<Product> products;

    private ProductDatabase(){
        products = new ArrayList<>();
    }

    public static ProductDatabase getInstance(){
        if (instance == null) {
            instance = new ProductDatabase();
        }
        return instance;
    }
    // create
    public void addProduct(Product p){
        products.add(p);
    }

    // read
    public List<Product> getAll(){
        return products;
    }

    //update
    public void updateProduct(String id, String newName , double newPrice){
        for (Product p : products ){
            if (p.getId().equals(id)) {
                p.setName(newName);
                p.setPrice(newPrice);
                return;
            }
        }
        System.out.println("Khong tim thay san pham!");
    }
    // delete
    public void deleteProduct(String id){
        products.removeIf(p -> p.getId().equals(id));
    }

}
