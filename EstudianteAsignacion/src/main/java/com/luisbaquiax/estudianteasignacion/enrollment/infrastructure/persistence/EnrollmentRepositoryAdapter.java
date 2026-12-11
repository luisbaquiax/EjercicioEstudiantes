package com.luisbaquiax.estudianteasignacion.enrollment.infrastructure.persistence;

import lombok.RequiredArgsConstructor;

import java.util.List;

import org.springframework.stereotype.Repository;
import org.springframework.dao.DataIntegrityViolationException;
import jakarta.persistence.EntityManager;
import com.luisbaquiax.estudianteasignacion.enrollment.domain.*;
import com.luisbaquiax.estudianteasignacion.course.domain.Course;
import com.luisbaquiax.estudianteasignacion.shared.domain.exception.BusinessRuleException;

@Repository
@RequiredArgsConstructor
public class EnrollmentRepositoryAdapter implements EnrollmentRepository {
    private final EnrollmentJpaRepository repository;
    private final EntityManager entityManager;

    public boolean exists(Long studentId, Long courseId) {
        return repository.existsByStudentIdAndCourseId(studentId, courseId);
    }

    public long countByCourseId(Long courseId) {
        return repository.countByCourseId(courseId);
    }

    public Enrollment save(Enrollment value) {
        var entity = new EnrollmentEntity();
        entity.studentId = value.studentId();
        entity.courseId = value.courseId();
        try {
            entity = repository.saveAndFlush(entity);
            return new Enrollment(entity.id, entity.studentId, entity.courseId);
        } catch (DataIntegrityViolationException exception) {
            throw new BusinessRuleException("COURSE_ALREADY_ASSIGNED", "El curso ya está asignado");
        }
    }

    public List<Course> findCoursesByStudentId(Long studentId) {
        return entityManager
                .createQuery(
                        """
                                select new com.luisbaquiax.estudianteasignacion.course.domain.Course(c.id,c.codigo,c.nombre,c.cupo) 
                                from CourseEntity c, EnrollmentEntity e 
                                where e.studentId = :studentId 
                                and e.courseId = c.id
                                """,
                        Course.class)
                .setParameter("studentId", studentId)
                .getResultList();
    }
}
