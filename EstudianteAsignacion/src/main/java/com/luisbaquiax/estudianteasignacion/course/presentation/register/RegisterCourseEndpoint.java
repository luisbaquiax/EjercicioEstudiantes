package com.luisbaquiax.estudianteasignacion.course.presentation.register;

import lombok.RequiredArgsConstructor;

import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;
import org.springframework.http.*;
import com.luisbaquiax.estudianteasignacion.course.application.register.*;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
@RestController
@RequestMapping("/api/courses")
@RequiredArgsConstructor
public class RegisterCourseEndpoint {
    private final RegisterCourseUseCase useCase;
    @Operation(summary = "Registrar curso",
        responses =
        {
            @ApiResponse(responseCode = "201", description = "Creado")
            ,
                @ApiResponse(responseCode = "400", description = "Entrada inválida",
                    content = @io.swagger.v3.oas.annotations.media.Content(mediaType = "application/json",
                        schema = @io.swagger.v3.oas.annotations.media.Schema(
                            implementation =
                                com.luisbaquiax.estudianteasignacion.shared.presentation.error.ApiError.class))),
                @ApiResponse(responseCode = "409", description = "Ya existe",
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
    @PostMapping
    public ResponseEntity<RegisterCourseResponse>
    execute(@Valid @RequestBody RegisterCourseRequest request) {
        var result = useCase.execute(new RegisterCourseCommand(request.codigo(), request.nombre(), request.cupo()));
        return ResponseEntity.status(HttpStatus.CREATED)
            .body(new RegisterCourseResponse(result.id(), result.codigo(), result.nombre(), result.cupo()));
    }
}
