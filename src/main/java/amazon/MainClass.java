package amazon;

import java.util.List;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class MainClass {

    public static void main(String[] args) {
        EventBus eventBus = new EventBus();
        eventBus.registerListener(new NotifListener());


        Product shampoo = new Product.Builder("shampoo", "shampoo", 20.0)
                .category(ProductCategory.TOILETRIES).build();
        Product soap = new Product.Builder("soap", "soap", 10.0)
                .category(ProductCategory.TOILETRIES).build();
        Product shoes = new Product.Builder("shoes", "shoes", 120.0)
                .category(ProductCategory.CLOTHING).build();
        List<Product> products = List.of(shampoo, soap, shoes);

        CatalogService catalogService = new CatalogService(new InMemoryProductRepository());
        products.forEach(catalogService::addProduct);

        InventoryService inventoryService = new InventoryService(new InMemoryInventoryRepository());
        products.forEach( product -> inventoryService.addToInventory(product.getId(), 5));

        checkStock(products, inventoryService);


        User user1 = new User("1","vishali", "hyd");
        CartService cartService = new CartService(new InMemoryCartRepository());
        Cart user1Cart = cartService.createEmptyCart(user1.getId());


        cartService.addToCart(user1Cart.getUserId(), shampoo, 3);
        cartService.addToCart(user1Cart.getUserId(), shoes, 1);


        User user2 = new User("2","vineetha", "hyd");
        Cart user2Cart = cartService.createEmptyCart(user2.getId());


        cartService.addToCart(user2Cart.getUserId(), shampoo, 5);
        cartService.addToCart(user2Cart.getUserId(), shoes, 4);
        try {
            OrderService orderService = new OrderService(new InMemoryOrderRepository(), inventoryService,
                    new PaymentService(), eventBus);
            CountDownLatch latch = new CountDownLatch(2);
            ExecutorService executors = Executors.newFixedThreadPool(2);
            executors.submit(() ->
            {
                Order order = orderService.createOrder(user1Cart);
                System.out.println(order);
                latch.countDown();
            });
            executors.submit(() ->
            {
                Order order2 = orderService.createOrder(user2Cart);
                System.out.println(order2);
                latch.countDown();
            });
            latch.await();
            checkStock(products, inventoryService);
            executors.shutdown();

        }catch (OutOfStockException e){
            System.out.println(e);
        }catch (InvalidOrderStateException e){
            System.out.println(e);
        }catch (Exception e){
            System.out.println(e);
        }

    }



    public static void checkStock(List<Product> products, InventoryService inventoryService){
        System.out.println("current stock");
        products.forEach(product -> {
            int availability = inventoryService.checkAvailability(product.getId());
            System.out.println(product.getId() + " qty is "+availability);
        });
    }
}
