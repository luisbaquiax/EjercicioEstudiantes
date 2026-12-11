package com.luisbaquiax.estudianteasignacion.student.domain;

import java.util.Optional;

public interface StudentRepository {
    boolean existsByCarne(String carne);

    boolean existsByCorreo(String correo);

    Student save(Student student);

    Optional<Student> findById(Long id);
}
