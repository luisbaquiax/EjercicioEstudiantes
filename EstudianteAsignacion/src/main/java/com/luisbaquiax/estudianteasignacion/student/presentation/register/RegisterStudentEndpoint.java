package com.luisbaquiax.estudianteasignacion.student.presentation.register;

import lombok.RequiredArgsConstructor;

import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;
import org.springframework.http.*;
import com.luisbaquiax.estudianteasignacion.student.application.register.*;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;

@RestController
@RequestMapping("/api/students")
@RequiredArgsConstructor
public class RegisterStudentEndpoint {
    private final RegisterStudentUseCase useCase;


    @Operation(summary = "Registrar estudiante",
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
    public ResponseEntity<RegisterStudentResponse>
    execute(@Valid @RequestBody RegisterStudentRequest request) {
        var result = useCase.execute(new RegisterStudentCommand(request.carne(), request.nombre(), request.correo()));
        return ResponseEntity.status(HttpStatus.CREATED)
            .body(new RegisterStudentResponse(result.id(), result.carne(), result.nombre(), result.correo()));
    }
}
