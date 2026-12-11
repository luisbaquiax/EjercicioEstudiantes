package com.luisbaquiax.estudianteasignacion.enrollment.application.liststudentcourses;

import lombok.RequiredArgsConstructor;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import com.luisbaquiax.estudianteasignacion.student.domain.StudentRepository;
import com.luisbaquiax.estudianteasignacion.enrollment.domain.EnrollmentRepository;
import com.luisbaquiax.estudianteasignacion.shared.domain.exception.ResourceNotFoundException;

@Service
@RequiredArgsConstructor
public class ListStudentCoursesService implements ListStudentCoursesUseCase {
    private final StudentRepository students;
    private final EnrollmentRepository enrollments;

    @Override
    @Transactional(readOnly = true)
    public List<StudentCourseResult> execute(ListStudentCoursesQuery query) {
        students.findById(query.studentId())
                .orElseThrow(() -> new ResourceNotFoundException("Estudiante no encontrado"));

        return enrollments.findCoursesByStudentId(query.studentId())
                .stream()
                .map(course -> new StudentCourseResult(course.id(), course.codigo(), course.nombre(), course.cupo()))
                .toList();
    }
}
