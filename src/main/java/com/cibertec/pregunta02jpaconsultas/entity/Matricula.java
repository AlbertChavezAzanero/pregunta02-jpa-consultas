package com.cibertec.pregunta02jpaconsultas.entity;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Data
public class Matricula {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    private Alumno alumno;

    @ManyToOne
    private Curso curso;
}