package dao;

import java.util.List;
import model.Menu;

public interface MenuDAO {
    boolean addMenu(Menu menu);

    Menu getMenuById(int menuId);

    List<Menu> getMenusByRestaurantId(int restaurantId);

    boolean updateMenu(Menu menu);

    boolean deleteMenu(int menuId);

    List<Menu> getAllMenus();
}
