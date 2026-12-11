package com.luisbaquiax.estudianteasignacion.course.infrastructure.persistence;

import lombok.RequiredArgsConstructor;

import java.util.Optional;
import java.util.List;

import org.springframework.stereotype.Repository;
import org.springframework.dao.DataIntegrityViolationException;
import com.luisbaquiax.estudianteasignacion.course.domain.*;
import com.luisbaquiax.estudianteasignacion.shared.domain.exception.DuplicateResourceException;

@Repository
@RequiredArgsConstructor
public class CourseRepositoryAdapter implements CourseRepository {
    private final CourseJpaRepository repository;

    public boolean existsByCodigo(String value) {
        return repository.existsByCodigo(value);
    }

    public Course save(Course value) {
        var courseEntity = new CourseEntity();
        courseEntity.codigo = value.codigo();
        courseEntity.nombre = value.nombre();
        courseEntity.cupo = value.cupo();
        try {
            return map(repository.saveAndFlush(courseEntity));
        } catch (DataIntegrityViolationException exception) {
            throw new DuplicateResourceException("codigo ya registrado");
        }
    }

    public Optional<Course> findByIdForUpdate(Long id) {
        return repository.findByIdForUpdate(id).map(this::map);
    }

    public List<Course> findAll() {
        return repository.findAll().stream().map(this::map).toList();
    }

    private Course map(CourseEntity entity) {
        return new Course(entity.id, entity.codigo, entity.nombre, entity.cupo);
    }
}
