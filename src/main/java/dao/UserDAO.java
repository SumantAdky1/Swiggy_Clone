package dao;

import model.User;
import java.util.List;

public interface UserDAO {

    boolean addUser(User user);

    User getUserById(int id);

    List<User> getAllUsers();

    boolean updateUser(User user);

    boolean deleteUser(int id);

    // ✅ ADD THIS METHOD FOR LOGIN
    User login(String username, String password);
}
