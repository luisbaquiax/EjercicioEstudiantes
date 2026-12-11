package com.luisbaquiax.estudianteasignacion.enrollment.application.liststudentcourses;

import java.util.List;

public interface ListStudentCoursesUseCase {
    List<StudentCourseResult> execute(ListStudentCoursesQuery query);
}
