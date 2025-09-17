package hcmute.edu.vn.Service;

import java.util.List;
import java.util.Optional;

import hcmute.edu.vn.Entity.Category;

public interface CategoryService {

    List<Category> getAllCategories(int userId, int roleId);

    Optional<Category> getCategoryById(int cateId, int userId, int roleId);

    Category createCategory(Category category, int userId, int roleId);

    Category updateCategory(int cateId, Category updatedCategory, int userId, int roleId);

    void deleteCategory(int cateId, int userId, int roleId);

    List<Category> findByCategoryName(String catename, int userId, int roleId);

    long countCategoriesByUser(int userId, int roleId);
}