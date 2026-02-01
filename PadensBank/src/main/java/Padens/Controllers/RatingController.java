package Padens.Controllers;

import Padens.Models.Rating;
import Padens.Services.RatingService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/ratings")
public class RatingController {

    @Autowired
    private RatingService ratingService;

    final Logger logger = LoggerFactory.getLogger(RatingController.class);

    @GetMapping("")
    public ResponseEntity<Object> getAllRatings() {
        try {
            List<Rating> ratings = ratingService.getAllRatings();

            return ResponseEntity.ok(ratings);
        } catch (Exception e) {
            logger.error("Error getting all ratings", e);

            return new ResponseEntity<>(e.getMessage(), HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    @PostMapping("")
    public ResponseEntity<Object> addRating(@RequestBody Rating rating) {
        try {
            boolean success = ratingService.addRating(rating);

            if (success) {
                return new ResponseEntity<>("Rating added successfully", HttpStatus.CREATED);
            } else {
                return new ResponseEntity<>("Failed to add rating", HttpStatus.BAD_REQUEST);
            }
        } catch (Exception e) {
            logger.error("Error adding rating", e);

            return new ResponseEntity<>(e.getMessage(), HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }
}
