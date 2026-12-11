package com.luisbaquiax.estudianteasignacion.course.application.list;

import java.util.List;

import com.luisbaquiax.estudianteasignacion.course.domain.CourseRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class ListCoursesService implements ListCoursesUseCase {
    private final CourseRepository repository;

    @Override
    @Transactional(readOnly = true)
    public List<ListCourseResult> execute() {
        return repository.findAll().stream()
                .map(course -> new ListCourseResult(course.id(), course.codigo(), course.nombre(), course.cupo()))
                .toList();
    }
}
