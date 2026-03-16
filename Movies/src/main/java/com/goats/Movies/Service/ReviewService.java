package com.goats.Movies.Service;

import com.goats.Movies.Models.Movie;
import com.goats.Movies.Models.Review;
import com.goats.Movies.Repo.ReviewRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.mongodb.core.MongoTemplate;
import org.springframework.data.mongodb.core.query.Criteria;
import org.springframework.data.mongodb.core.query.Update;
import org.springframework.stereotype.Service;

@Service
public class ReviewService {
    @Autowired
    private ReviewRepository repo;

    @Autowired
    private MongoTemplate template;
    public Review createReview(String rBody , String imdbId){
        Review review = repo.insert(new Review(rBody));

        template.update(Movie.class)
                .matching(Criteria.where("imdbId").is(imdbId))
                .apply(new Update().push("reviewIds").value(review))
                .first();

        return review;

    }
}
