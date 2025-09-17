package hcmute.edu.vn.Service.Implements;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import hcmute.edu.vn.Entity.Category;
import hcmute.edu.vn.Entity.User;
import hcmute.edu.vn.Repository.CategoryRepository;
import hcmute.edu.vn.Repository.UserRepository;
import hcmute.edu.vn.Service.CategoryService;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.transaction.Transactional;

@Service
public class CategoryServiceImpl implements CategoryService {

    @Autowired
    private CategoryRepository categoryRepository;

    @Autowired
    private UserRepository userRepository;

    @PersistenceContext
    private EntityManager entityManager;

    @Override
    public List<Category> getAllCategories(int userId, int roleId) {
        if (roleId == 1 || roleId == 3) { // Admin
            return categoryRepository.findAllCategories();
        } else { // Manager or User
            return categoryRepository.findByUserId(userId);
        }
    }

    @Override
    public Optional<Category> getCategoryById(int cateId, int userId, int roleId) {
        Optional<Category> category = categoryRepository.findById(cateId);
        if (category.isPresent()) {
            if (roleId == 1 || category.get().getUser().getId() == userId) {
                return category;
            }
        }
        return Optional.empty();
    }

    @Override
    @Transactional
    public Category createCategory(Category category, int userId, int roleId) {
        Optional<User> user = userRepository.findById(userId);
        if (user.isPresent()) {
            category.setUser(user.get());
            return categoryRepository.save(category);
        }
        throw new RuntimeException("User not found");
    }

    @Override
    @Transactional
    public Category updateCategory(int cateId, Category updatedCategory, int userId, int roleId) {
        Optional<Category> existingCategory = categoryRepository.findById(cateId);
        if (existingCategory.isPresent()) {
            if (roleId == 1 || existingCategory.get().getUser().getId() == userId) {
                entityManager.createNamedQuery("Category.updateNameById")
                        .setParameter("catename", updatedCategory.getCatename())
                        .setParameter("cateid", cateId)
                        .executeUpdate();
                existingCategory.get().setCatename(updatedCategory.getCatename());
                existingCategory.get().setImages(updatedCategory.getImages());
                return categoryRepository.save(existingCategory.get());
            }
            throw new RuntimeException("Unauthorized to update this category");
        }
        throw new RuntimeException("Category not found");
    }

    @Override
    @Transactional
    public void deleteCategory(int cateId, int userId, int roleId) {
        Optional<Category> category = categoryRepository.findById(cateId);
        if (category.isPresent()) {
            if (roleId == 1 || category.get().getUser().getId() == userId) {
                entityManager.createNamedQuery("Category.deleteById")
                        .setParameter("cateid", cateId)
                        .executeUpdate();
            } else {
                throw new RuntimeException("Unauthorized to delete this category");
            }
        } else {
            throw new RuntimeException("Category not found");
        }
    }

    @Override
    public List<Category> findByCategoryName(String catename, int userId, int roleId) {
        if (roleId == 1) {
            return categoryRepository.findByCategoryNameLike("%" + catename + "%");
        } else {
            return categoryRepository.findByUserId(userId).stream()
                    .filter(c -> c.getCatename().contains(catename))
                    .toList();
        }
    }

    @Override
    public long countCategoriesByUser(int userId, int roleId) {
        if (roleId == 1) {
            return categoryRepository.count();
        }
        return categoryRepository.countByUserId(userId);
    }
}