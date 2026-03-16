package com.goats.Movies.Controller;

import com.goats.Movies.Models.Movie;
import com.goats.Movies.Service.MovieService;
import org.bson.types.ObjectId;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

//@RestController
//@RequestMapping("/api/v1/movies")
//public class MovieController {
//    @Autowired
//    private MovieService service;
//
//    @GetMapping
//    public ResponseEntity<List<Movie>> getAllMovies(){
//
//        return ResponseEntity.ok(service.getAllMovies());
//    }
//}
// add import
import java.util.Optional;
import java.util.logging.Logger;

@RestController
@RequestMapping("/api/v1/movies")
@CrossOrigin(origins = "http://localhost:3000")
public class MovieController {
    private final Logger log = Logger.getLogger(MovieController.class.getName());

    @Autowired
    private MovieService service;

    @GetMapping
    public ResponseEntity<List<Movie>> getAllMovies(){

        return ResponseEntity.ok(service.getAllMovies());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Optional<Movie>> getMovieById(@PathVariable String id){
        return new ResponseEntity<Optional<Movie>>(service.singleMovie(id) , HttpStatus.OK);
    }



}

