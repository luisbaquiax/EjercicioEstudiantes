package com.luisbaquiax.estudianteasignacion.course.domain;

import java.util.Optional;
import java.util.List;

public interface CourseRepository {
    boolean existsByCodigo(String codigo);

    Course save(Course course);

    List<Course> findAll();

    Optional<Course> findByIdForUpdate(Long id);
}
