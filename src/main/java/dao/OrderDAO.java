package dao;

import java.util.List;
import model.Order;

public interface OrderDAO {
    boolean addOrder(Order order);

    Order getOrderById(int orderId);

    boolean updateOrder(Order order);

    boolean deleteOrder(int orderId);

    List<Order> getAllOrders();

    List<Order> getOrdersByUser(int userId);

    List<Order> getOrdersByRestaurant(int restaurantId);
}
