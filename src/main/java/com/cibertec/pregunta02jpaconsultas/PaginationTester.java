package com.cibertec.pregunta02jpaconsultas;

import com.cibertec.pregunta02jpaconsultas.entity.Alumno;
import com.cibertec.pregunta02jpaconsultas.entity.Curso;
import com.cibertec.pregunta02jpaconsultas.entity.Matricula;
import com.cibertec.pregunta02jpaconsultas.repository.AlumnoRepository;
import com.cibertec.pregunta02jpaconsultas.repository.CursoRepository;
import com.cibertec.pregunta02jpaconsultas.repository.MatriculaRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Component;
import java.util.List;

@Component
public class PaginationTester implements CommandLineRunner {

    private final AlumnoRepository alumnoRepository;
    private final CursoRepository cursoRepository;
    private final MatriculaRepository matriculaRepository;

    public PaginationTester(AlumnoRepository alumnoRepository, CursoRepository cursoRepository, MatriculaRepository matriculaRepository) {
        this.alumnoRepository = alumnoRepository;
        this.cursoRepository = cursoRepository;
        this.matriculaRepository = matriculaRepository;
    }

    @Override
    public void run(String... args) {
        // --- 1. LIMPIAR Y PREPARAR LA BASE DE DATOS ---
        System.out.println("--- 🗑️ Limpiando la base de datos... ---");
        matriculaRepository.deleteAll();
        cursoRepository.deleteAll();
        alumnoRepository.deleteAll();

        System.out.println("--- 📚 Insertando un conjunto de datos unificado... ---");
        // Alumnos
        Alumno alu1 = createAlumno("Carlos Perez", "carlos.perez@cibertec.com");
        Alumno alu2 = createAlumno("Maria Lopez", "maria.lopez@cibertec.com");
        alumnoRepository.saveAll(List.of(alu1, alu2));

        // Cursos
        Curso c1 = createCurso("Desarrollo de Aplicaciones Web con Java", 5);
        Curso c2 = createCurso("Java Avanzado y Patrones de Diseño", 4);
        Curso c3 = createCurso("Base de Datos con MySQL", 4);
        Curso c4 = createCurso("Introducción a la Programación", 3);
        cursoRepository.saveAll(List.of(c1, c2, c3, c4));

        // Matrículas
        Matricula m1 = createMatricula(alu1, c1); // Carlos en "Desarrollo Web con Java"
        Matricula m2 = createMatricula(alu1, c2); // Carlos en "Java Avanzado"
        Matricula m3 = createMatricula(alu2, c3); // Maria en "Base de Datos"
        matriculaRepository.saveAll(List.of(m1, m2, m3));
        System.out.println("--- Datos cargados correctamente. ---\n");


        // --- 2. EJECUTAR TODAS LAS PRUEBAS ---
        probarBusquedaParcial();
        probarBusquedaPorEmail();
        probarPaginacionYOrdenamiento();
    }

    private void probarBusquedaParcial() {
        System.out.println("--- [Prueba 1] Buscando cursos por nombre parcial 'Java' ---");
        List<Curso> cursosConJava = cursoRepository.buscarPorNombreParcial("Java");
        cursosConJava.forEach(c -> System.out.println("  -> Encontrado: " + c.getNombre()));
        System.out.println();
    }

    private void probarBusquedaPorEmail() {
        System.out.println("--- [Prueba 2] Buscando matrículas de 'carlos.perez@cibertec.com' ---");
        List<Matricula> matriculasDeCarlos = matriculaRepository.buscarPorEmailDeAlumno("carlos.perez@cibertec.com");
        matriculasDeCarlos.forEach(m -> System.out.println("  -> Matriculado en: " + m.getCurso().getNombre()));
        System.out.println();
    }

    private void probarPaginacionYOrdenamiento() {
        System.out.println("--- [Prueba 3] Paginación de cursos con > 3 créditos (Página 1, 2 por pág, orden desc) ---");
        Pageable pageRequest = PageRequest.of(0, 2, Sort.by("nombre").descending());
        Page<Curso> pagina = cursoRepository.findByCreditosGreaterThan(3, pageRequest);

        System.out.println("  Total de Cursos que cumplen: " + pagina.getTotalElements());
        System.out.println("  Total de Páginas: " + pagina.getTotalPages());
        pagina.getContent().forEach(c -> System.out.println("  -> Curso en Página: " + c.getNombre()));
        System.out.println();
    }

    // Métodos de ayuda para crear objetos de forma limpia
    private Alumno createAlumno(String nombre, String email) { Alumno a = new Alumno(); a.setNombre(nombre); a.setEmail(email); return a; }
    private Curso createCurso(String nombre, int creditos) { Curso c = new Curso(); c.setNombre(nombre); c.setCreditos(creditos); return c; }
    private Matricula createMatricula(Alumno a, Curso c) { Matricula m = new Matricula(); m.setAlumno(a); m.setCurso(c); return m; }
}