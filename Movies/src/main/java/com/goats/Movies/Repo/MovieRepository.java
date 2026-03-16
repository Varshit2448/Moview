package com.goats.Movies.Repo;

import com.goats.Movies.Models.Movie;
import org.bson.types.ObjectId;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface MovieRepository extends MongoRepository<Movie , ObjectId> {
    Optional<Movie> findMovieByImdbId(String imdbId);
}
