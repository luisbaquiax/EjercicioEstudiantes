package com.luisbaquiax.estudianteasignacion.course.application.register;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import com.luisbaquiax.estudianteasignacion.course.domain.*;
import com.luisbaquiax.estudianteasignacion.shared.domain.exception.DuplicateResourceException;

@Service
@RequiredArgsConstructor
public class RegisterCourseService implements RegisterCourseUseCase {
    private final CourseRepository repository;

    @Override
    @Transactional
    public RegisterCourseResult execute(RegisterCourseCommand command) {
        if (repository.existsByCodigo(command.codigo()))
            throw new DuplicateResourceException("Codigo ya registrado");

        var saved = repository.save(new Course(null, command.codigo(), command.nombre(), command.cupo()));

        return new RegisterCourseResult(saved.id(), saved.codigo(), saved.nombre(), saved.cupo());
    }
}
