package com.luisbaquiax.estudianteasignacion.student.infrastructure.persistence;

import org.springframework.data.jpa.repository.JpaRepository;

public interface StudentJpaRepository extends JpaRepository<StudentEntity, Long> {
    boolean existsByCarne(String carne);

    boolean existsByCorreo(String correo);
}
