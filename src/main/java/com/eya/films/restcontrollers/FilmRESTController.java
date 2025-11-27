package com.eya.films.restcontrollers;


import java.util.List;

import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody; 
import org.springframework.web.bind.annotation.RequestMapping; 
import org.springframework.web.bind.annotation.RequestMethod; 
import org.springframework.web.bind.annotation.RestController; 
import com.eya.films.entities.Film; 
import com.eya.films.service.FilmService;

@RestController 
@RequestMapping("/api") 
@CrossOrigin("*") 
public class FilmRESTController { 
	@Autowired 
	FilmService filmService; 
	//@RequestMapping(method=RequestMethod.GET) 
	@GetMapping() 
	public List<Film> getAllFilms() { 
		return filmService.getAllFilms(); 
	}  
	
	//@RequestMapping(value="/{id}",method = RequestMethod.GET) 
	@GetMapping("/{id}") 
	public Film getFilmById(@PathVariable("id") Long id) {  
		return filmService.getFilm(id); 
	}
	
	//@RequestMapping(method = RequestMethod.POST) 
	@PostMapping() 
	public Film createFilm(@RequestBody Film film) { 
		return filmService.saveFilm(film); 
	} 
	
	//@RequestMapping(method = RequestMethod.PUT) 
	@PutMapping("/{id}")
	public Film updateFilm(@PathVariable("id") Long id ,@RequestBody Film film) {
		film.setIdFilm(id);
		return filmService.updateFilm(film); 
	} 
	
	//@RequestMapping(value="/{id}",method = RequestMethod.DELETE) 
	@DeleteMapping("/{id}") 
	public void deleteFilm(@PathVariable("id") Long id) 
	{ 
		filmService.deleteFilmById(id); 
	} 
	
	//@RequestMapping(value="/filsgen/{idGen}",method = RequestMethod.GET) 
	@GetMapping("/filsgen/{idGen}") 
	public List<Film> getFilmsByGenId(@PathVariable("idGen") Long idGen) { 
		return filmService.findByGenreIdGen(idGen); 
	} 
	
	@RequestMapping(value="/filsByName/{nom}",method = RequestMethod.GET) 
	 public List<Film> findByNomFilmContains(@PathVariable("nom") String nom) { 
	  return filmService.findByNomFilmContains(nom); 
	 } 
	
	
} 