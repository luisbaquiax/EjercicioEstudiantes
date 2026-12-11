package com.luisbaquiax.estudianteasignacion.student.application.register;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import com.luisbaquiax.estudianteasignacion.student.domain.*;
import com.luisbaquiax.estudianteasignacion.shared.domain.exception.DuplicateResourceException;

@Service
@RequiredArgsConstructor
public class RegisterStudentService implements RegisterStudentUseCase {
    private final StudentRepository repository;

    @Override
    @Transactional
    public RegisterStudentResult execute(RegisterStudentCommand command) {
        if (repository.existsByCarne(command.carne()))
            throw new DuplicateResourceException("Carne ya registrado");

        if (repository.existsByCorreo(command.correo()))
            throw new DuplicateResourceException("Correo ya registrado");

        var saved = repository.save(new Student(null, command.carne(), command.nombre(), command.correo()));

        return new RegisterStudentResult(saved.id(), saved.carne(), saved.nombre(), saved.correo());
    }
}
