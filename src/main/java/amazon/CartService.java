package amazon;

import java.util.ArrayList;

public class CartService {

    private final CartRepository cartRepository;

    public CartService(CartRepository cartRepository){
        this.cartRepository = cartRepository;
    }

    public  Cart createEmptyCart(String userId){
        Cart cart = new Cart(userId, "cart"+userId);
        return cartRepository.updateCart(cart);
    }
    public Cart addToCart(String userId, Product product, int qty){
        Cart cart = cartRepository.getCart(userId);
        cart.getCartItems().add(new CartItem(product.getId(), qty, product.getPrice()));
        return cartRepository.updateCart(cart);
    }


    public void clearCart(String userId){
        Cart cart = cartRepository.getCart(userId);
        if (cart!=null){
            cart.setCartItems(new ArrayList<>());
            cartRepository.updateCart(cart);
        }

    }
}
