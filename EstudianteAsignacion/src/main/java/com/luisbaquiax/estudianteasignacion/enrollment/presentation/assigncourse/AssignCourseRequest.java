package com.luisbaquiax.estudianteasignacion.enrollment.presentation.assigncourse;

import jakarta.validation.constraints.NotNull;

public record AssignCourseRequest(@NotNull(message = "es obligatorio") Long courseId) {
}
