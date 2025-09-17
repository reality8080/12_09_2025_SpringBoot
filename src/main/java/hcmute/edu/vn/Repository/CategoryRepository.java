package hcmute.edu.vn.Repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import hcmute.edu.vn.Entity.Category;

public interface CategoryRepository extends JpaRepository<Category, Integer> {

    @Query(name = "Category.findAll")
    List<Category> findAllCategories();

    @Query(name = "Category.findByCategoryName")
    List<Category> findByCategoryNameLike(String catename);

    @Query(name = "Category.findByCategoryUser")
    List<Category> findByUserId(int userId);

    @Query(name = "Category.findByExactName")
    List<Category> findByCatename(String catename);

    @Query(name = "Category.findWithImages")
    List<Category> findWithImages();

    @Query(name = "Category.countByUser")
    long countByUserId(int userId);
}
