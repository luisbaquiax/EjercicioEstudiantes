package com.luisbaquiax.estudianteasignacion.course.infrastructure.persistence;

import jakarta.persistence.*;

@Entity
@Table(name = "courses")
public class CourseEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    public Long id;
    @Column(nullable = false, unique = true)
    public String codigo;
    @Column(nullable = false)
    public String nombre;
    @Column(nullable = false)
    public int cupo;

}
