package com.luisbaquiax.estudianteasignacion.enrollment.domain;

import java.util.List;

import com.luisbaquiax.estudianteasignacion.course.domain.Course;

public interface EnrollmentRepository {
    boolean exists(Long studentId, Long courseId);

    long countByCourseId(Long courseId);

    Enrollment save(Enrollment enrollment);

    List<Course> findCoursesByStudentId(Long studentId);
}
