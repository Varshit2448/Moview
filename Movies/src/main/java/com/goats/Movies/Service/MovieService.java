package com.goats.Movies.Service;

import com.goats.Movies.Models.Movie;
import com.goats.Movies.Repo.MovieRepository;
import org.bson.types.ObjectId;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class MovieService {
    @Autowired
    private MovieRepository repo;
    public List<Movie> getAllMovies(){
        return repo.findAll();
    }

    public Optional<Movie> singleMovie(String imdbId){
        return repo.findMovieByImdbId(imdbId);
    }

}
