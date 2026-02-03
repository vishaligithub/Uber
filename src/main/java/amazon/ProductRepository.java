package amazon;

public interface ProductRepository {

    void  addProduct(Product product);
    Product getProduct(String id);
}
