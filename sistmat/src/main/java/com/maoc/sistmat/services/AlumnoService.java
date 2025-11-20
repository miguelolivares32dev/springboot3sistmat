package com.maoc.sistmat.services;

import java.util.Iterator;
import java.util.List;
import java.util.ArrayList;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.maoc.sistmat.entities.Alumno;
import com.maoc.sistmat.repositories.AlumnoRepository;

@Service
public class AlumnoService {

	
	@Autowired
	private AlumnoRepository alumnoRepository;
	
	
	public List<Alumno> getAll(){
		Iterable<Alumno> ialumno2 =alumnoRepository.findAll();
	    Iterator<Alumno> ialumno =	ialumno2.iterator();
	    List<Alumno> listaAlumno = new ArrayList<Alumno>();
		while(ialumno.hasNext()) {
			Alumno alumno = ialumno.next();
			listaAlumno.add(alumno);
		}
		
		return listaAlumno;
	}
	
	public Alumno getById(Long id) {
		return alumnoRepository.findById(id).get();
	}
	
	public void save(Alumno alumno) {
		alumnoRepository.save(alumno);
	}
	public void update(Long id, Alumno alumno) {
		Alumno alumnoUpdate = alumnoRepository.findById(id).get();
		alumnoUpdate.setDni(alumno.getDni());
		alumnoUpdate.setEdad(alumno.getEdad());
		alumnoUpdate.setNombre(alumno.getNombre());
		alumnoUpdate.setPrimerApellido(alumno.getPrimerApellido());
		alumnoUpdate.setSegundoApellido(alumno.getSegundoApellido());
		alumnoUpdate.setSexo(alumno.getSexo());
		alumnoUpdate.setTelefono(alumno.getTelefono());
		alumnoRepository.save(alumnoUpdate);
	}
	
	public void delete(Long id) {
		Alumno alumnoDelete = alumnoRepository.findById(id).get();
		alumnoRepository.delete(alumnoDelete);
	}
	
}
