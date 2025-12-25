package dao;

import model.Cart;

public interface CartDAO {

    void addToCart(Cart cart);

    Cart getCart(int id);

    void updateCart(Cart cart);

    void deleteCart(int id);
}
