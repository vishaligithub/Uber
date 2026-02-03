package amazon;

public class CatalogService {

    private final ProductRepository productRepository;

    public CatalogService(ProductRepository productRepository){
        this.productRepository = productRepository;
    }

    public void  addProduct(Product product){
        productRepository.addProduct(product);
    }

    private Product getProductById(String id){
        return productRepository.getProduct(id);
    }
}
