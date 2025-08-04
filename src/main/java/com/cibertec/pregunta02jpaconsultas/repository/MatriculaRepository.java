package com.cibertec.pregunta02jpaconsultas.repository;

import com.cibertec.pregunta02jpaconsultas.entity.Matricula;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface MatriculaRepository extends JpaRepository<Matricula, Long> {

    @Query("SELECT m FROM Matricula m WHERE m.alumno.email = :emailAlumno")
    List<Matricula> buscarPorEmailDeAlumno(@Param("emailAlumno") String emailAlumno);
}