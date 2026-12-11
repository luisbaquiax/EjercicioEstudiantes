package com.luisbaquiax.estudianteasignacion.student.infrastructure.persistence;

import lombok.RequiredArgsConstructor;

import java.util.Optional;

import org.springframework.stereotype.Repository;
import org.springframework.dao.DataIntegrityViolationException;
import com.luisbaquiax.estudianteasignacion.student.domain.*;
import com.luisbaquiax.estudianteasignacion.shared.domain.exception.DuplicateResourceException;

@Repository
@RequiredArgsConstructor
public class StudentRepositoryAdapter implements StudentRepository {
    private final StudentJpaRepository repository;


    public boolean existsByCarne(String value) {
        return repository.existsByCarne(value);
    }

    public boolean existsByCorreo(String value) {
        return repository.existsByCorreo(value);
    }

    public Student save(Student value) {
        var entity = new StudentEntity();
        entity.carne = value.carne();
        entity.nombre = value.nombre();
        entity.correo = value.correo();
        try {
            return map(repository.saveAndFlush(entity));
        } catch (DataIntegrityViolationException exception) {
            throw new DuplicateResourceException("El carné o el correo ya está registrado");
        }
    }

    public Optional<Student> findById(Long id) {
        return repository.findById(id).map(this::map);
    }

    private Student map(StudentEntity entity) {
        return new Student(entity.id, entity.carne, entity.nombre, entity.correo);
    }
}
