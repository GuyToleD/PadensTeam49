package Padens.Controllers;

import Padens.Models.Category;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import Padens.Services.CategoryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/categories")
public class CategoryController {

    @Autowired
    private CategoryService categoryService;

    final Logger logger = LoggerFactory.getLogger(CategoryController.class);

    @GetMapping("")
    public ResponseEntity<Object> getAllCategories() {
        try {
            List<Category> categories = this.categoryService.getAllCategories();

            return ResponseEntity.ok(categories);
        } catch (Exception exception) {
            logger.error("Error getting all categories");

            return new ResponseEntity<>(exception.getMessage(), HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    @GetMapping("/{id}")
    public ResponseEntity<Object> getCategoryById(@PathVariable int id) {
        try {
            Category category = this.categoryService.getCategoryById(id);

            return ResponseEntity.ok(category);
        } catch (Exception exception) {
            logger.error("Error getting category by id: " + id);

            return new ResponseEntity<>(exception.getMessage(), HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }
}
