package com.luisbaquiax.estudianteasignacion.enrollment.presentation.liststudentcourses;

import lombok.RequiredArgsConstructor;

import java.util.List;
import org.springframework.web.bind.annotation.*;
import com.luisbaquiax.estudianteasignacion.enrollment.application.liststudentcourses.*;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
@RestController
@RequestMapping("/api/students/{id}/courses")
@RequiredArgsConstructor
public class ListStudentCoursesEndpoint {
    private final ListStudentCoursesUseCase useCase;
    @Operation(summary = "Listar cursos del estudiante",
        responses =
        {
            @ApiResponse(responseCode = "200", description = "Cursos")
            ,
                @ApiResponse(responseCode = "400", description = "Entrada inválida",
                    content = @io.swagger.v3.oas.annotations.media.Content(mediaType = "application/json",
                        schema = @io.swagger.v3.oas.annotations.media.Schema(
                            implementation =
                                com.luisbaquiax.estudianteasignacion.shared.presentation.error.ApiError.class))),
                @ApiResponse(responseCode = "404", description = "Estudiante inexistente",
                    content = @io.swagger.v3.oas.annotations.media.Content(mediaType = "application/json",
                        schema = @io.swagger.v3.oas.annotations.media.Schema(
                            implementation =
                                com.luisbaquiax.estudianteasignacion.shared.presentation.error.ApiError.class))),
                @ApiResponse(responseCode = "500", description = "Error interno",
                    content = @io.swagger.v3.oas.annotations.media.Content(mediaType = "application/json",
                        schema = @io.swagger.v3.oas.annotations.media.Schema(
                            implementation =
                                com.luisbaquiax.estudianteasignacion.shared.presentation.error.ApiError.class)))
        })
    @GetMapping
    public List<ListStudentCoursesResponse>
    execute(@PathVariable Long id) {
        return useCase.execute(new ListStudentCoursesQuery(id))
            .stream()
            .map(result -> new ListStudentCoursesResponse(result.id(), result.codigo(), result.nombre(), result.cupo()))
            .toList();
    }
}
