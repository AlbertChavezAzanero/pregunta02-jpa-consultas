package com.cibertec.pregunta02jpaconsultas.repository;

import com.cibertec.pregunta02jpaconsultas.entity.Curso;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;


@Repository
public interface CursoRepository extends JpaRepository<Curso, Long> {
    Page<Curso> findByCreditosGreaterThan(int creditos, Pageable pageable);

    @Query("SELECT c FROM Curso c WHERE c.nombre LIKE %:nombreParcial%")
    List<Curso> buscarPorNombreParcial(@Param("nombreParcial") String nombreParcial);


}
