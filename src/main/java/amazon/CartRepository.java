package amazon;

public interface CartRepository {

    Cart updateCart(Cart cart);
    Cart getCart(String userId);
}
