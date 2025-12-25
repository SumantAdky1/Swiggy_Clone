package dao;

import java.util.List;
import model.OrderItem;

public interface OrderItemDAO {
    void addOrderItem(OrderItem item);
    OrderItem getOrderItemById(int orderItemId);
    void updateOrderItem(OrderItem item);
    void deleteOrderItem(int orderItemId);
    List<OrderItem> getOrderItemsByOrder(int orderId);
    List<OrderItem> getAllOrderItems();
}
