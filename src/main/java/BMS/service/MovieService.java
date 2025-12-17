package BMS.service;

import BMS.models.Movie;
import BMS.repository.MovieRepository;

public class MovieService {

    private final MovieRepository repository;

    public MovieService(MovieRepository repository){
        this.repository = repository;
    }

    public void addMovie(Movie movie){
        repository.save(movie);
    }

    public Movie getMovieById(String movieId){
        return repository.findMovie(movieId);
    }
}
