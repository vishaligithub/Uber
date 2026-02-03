package amazon;

import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

public class OrderService {

    private final OrderRepository orderRepository;
    private final InventoryService inventoryService;
    private final PaymentService paymentService;
    private final EventBus eventBus;

    public OrderService(OrderRepository orderRepository, InventoryService inventoryService,
                        PaymentService paymentService, EventBus eventBus){
        this.orderRepository = orderRepository;
        this.inventoryService = inventoryService;
        this.paymentService = paymentService;
        this.eventBus = eventBus;

    }

    public Order createOrder(Cart userCart){

        try {
            boolean reserve = inventoryService.reserve(userCart.getCartItems());
            if (reserve){
                Map<String, Integer> productQtyMap = new HashMap<>();
                double totalPrice = 0;
                for (CartItem item : userCart.getCartItems()){
                    productQtyMap.put(item.getProductId(), item.getQty());
                    totalPrice+= item.getPricePerProduct();
                }
                Order order = new Order(UUID.randomUUID().toString(), userCart.getUserId(), totalPrice, productQtyMap);
                orderRepository.saveOrder(order);
                eventBus.publish("orderCreated", order.getId());
                return order;
            }
        }catch (OutOfStockException e){
            System.out.println("order could not be placed as some of the items from cart are not available");
            return null;
        }
        return null;
    }

    public Payment pay(String orderId, PaymentMethod paymentMethod){
        Order order = orderRepository.getOrder(orderId);
        if (order==null){
            throw new OrderNotFoundException(orderId);
        }
        PaymentRequest paymentRequest = new PaymentRequest(orderId, order.getPrice(), paymentMethod);
        Payment payment = paymentService.pay(paymentRequest);
        if (payment.getStatus().equals(PaymentStatus.COMPLETED)){
            order.pay();
            eventBus.publish("paymentDone", order.getId());

        }
        return payment;
    }

    public Order cancel(String orderId){
        Order order = orderRepository.getOrder(orderId);
        if (order==null){
            throw new OrderNotFoundException(orderId);
        }
        order.cancel();
        eventBus.publish("orderCancelled", order.getId());

        return order;
    }

    public Order ship(String orderId){
        Order order = orderRepository.getOrder(orderId);
        if (order==null){
            throw new OrderNotFoundException(orderId);
        }
        order.ship();
        return order;
    }

    public Order deliver(String orderId){
        Order order = orderRepository.getOrder(orderId);
        if (order==null){
            throw new OrderNotFoundException(orderId);
        }
        order.deliver();
        return order;
    }
}
