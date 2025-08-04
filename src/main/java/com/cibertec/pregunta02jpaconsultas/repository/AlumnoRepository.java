package com.cibertec.pregunta02jpaconsultas.repository;

import com.cibertec.pregunta02jpaconsultas.entity.Alumno;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface AlumnoRepository extends JpaRepository<Alumno, Long> {
}