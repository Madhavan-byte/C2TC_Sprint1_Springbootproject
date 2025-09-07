package tnsif.ShoppingMall.OrderingService;

import org.springframework.core.annotation.Order;

import java.util.List;

public interface OrderService {
    Order placeOrder(Order order);
    Order getOrderById(Long id);
    List<Order> getOrdersByCustomerId(Long customerId);
    Order updateOrderStatus(Long id, String status);
    void cancelOrder(Long id);
}
