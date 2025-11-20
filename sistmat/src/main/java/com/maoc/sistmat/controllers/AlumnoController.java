package com.maoc.sistmat.controllers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import com.maoc.sistmat.entities.Alumno;

import com.maoc.sistmat.services.AlumnoService;

@RestController
@RequestMapping(value="/api/alumnos")
@CrossOrigin("*")
public class AlumnoController {

	
	@Autowired
	private AlumnoService alumnoService;
	
	
	@GetMapping()
	public List<Alumno> getAll(){
		
		return alumnoService.getAll();
	}
	
	@GetMapping("/{id}")
	public Alumno getById(@PathVariable("id")Long id) {
		return alumnoService.getById(id);
	}
	
	@PutMapping("/{id}")
	public Alumno update(@PathVariable("id")Long id,@RequestBody Alumno alumno) {
		alumnoService.update(id, alumno);
		return alumno;
	}
	
	@PostMapping()
	public ResponseEntity<Alumno> post(@RequestBody Alumno alumno){
		
		alumnoService.save(alumno);
		
		return ResponseEntity.ok(alumno);
	}
	
	@DeleteMapping("/{id}")
	public void delete(@PathVariable("id") Long id) {
		alumnoService.delete(id);
	}
	
	
}
