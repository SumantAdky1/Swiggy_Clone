package dao;

import model.Category;

public interface CategoryDAO {

    void addCategory(Category category);

    Category getCategory(int id);

    void updateCategory(Category category);

    void deleteCategory(int id);
}
