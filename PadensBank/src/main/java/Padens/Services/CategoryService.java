package Padens.Services;

import Padens.Models.Category;
import Padens.Repositories.CategoryRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.sql.SQLException;
import java.util.List;

@Service
public class CategoryService {

    @Autowired
    private CategoryRepository categoryRepository;

    final Logger logger = LoggerFactory.getLogger(CategoryService.class);

    public List<Category> getAllCategories() throws SQLException {
        logger.info("Getting all categories");

        return this.categoryRepository.getCategories();
    }

    public Category getCategoryById(int id) throws SQLException {
        logger.info("Getting category by id: " + id);

        return this.categoryRepository.getCategoryById(id);
    }

}
