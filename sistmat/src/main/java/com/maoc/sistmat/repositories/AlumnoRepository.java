package com.maoc.sistmat.repositories;

import java.util.Optional;

import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.maoc.sistmat.entities.Alumno;

@Repository
public interface AlumnoRepository extends CrudRepository<Alumno,Long> {

	
	@Query("select a from Alumno a where a.id=:id")
	public Optional<Alumno> findById(@Param("id")Long id);
	
	
}
