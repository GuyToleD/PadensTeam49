package Padens.Services;

import Padens.Models.Rating;
import Padens.Repositories.RatingRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.sql.SQLException;
import java.util.List;

@Service
public class RatingService {

    @Autowired
    private RatingRepository ratingRepository;

    final Logger logger = LoggerFactory.getLogger(RatingService.class);

    public List<Rating> getAllRatings() throws SQLException {
        logger.info("Getting all ratings");
        return this.ratingRepository.getRatings();
    }

    public boolean addRating(Rating rating) throws SQLException {
        logger.info("Adding rating: " + rating);
        return this.ratingRepository.addRating(rating);
    }
}
