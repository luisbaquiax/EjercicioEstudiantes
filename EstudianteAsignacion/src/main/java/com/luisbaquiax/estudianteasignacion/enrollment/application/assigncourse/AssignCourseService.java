package com.luisbaquiax.estudianteasignacion.enrollment.application.assigncourse;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import com.luisbaquiax.estudianteasignacion.student.domain.StudentRepository;
import com.luisbaquiax.estudianteasignacion.course.domain.CourseRepository;
import com.luisbaquiax.estudianteasignacion.enrollment.domain.*;
import com.luisbaquiax.estudianteasignacion.shared.domain.exception.*;
@Service
@RequiredArgsConstructor
public class AssignCourseService implements AssignCourseUseCase {
    private final StudentRepository students;
    private final CourseRepository courses;
    private final EnrollmentRepository enrollments;

    @Override
    @Transactional
    public AssignCourseResult execute(AssignCourseCommand command) {
        students.findById(command.studentId())
            .orElseThrow(() -> new ResourceNotFoundException("Estudiante no encontrado"));

        var course = courses.findByIdForUpdate(command.courseId())
                         .orElseThrow(() -> new ResourceNotFoundException("Curso no encontrado"));

        if (enrollments.exists(command.studentId(), command.courseId()))
            throw new BusinessRuleException("COURSE_ALREADY_ASSIGNED", "El curso ya está asignado");

        if (!course.hasCapacity(enrollments.countByCourseId(command.courseId())))
            throw new BusinessRuleException("COURSE_FULL", "El curso no tiene cupo");

        var saved = enrollments.save(new Enrollment(null, command.studentId(), command.courseId()));

        return new AssignCourseResult(saved.id(), saved.studentId(), saved.courseId());
    }
}
