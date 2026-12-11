# Inscripción de estudiantes y cursos

API REST con Java 21, Spring Boot y H2 en memoria. Los datos se pierden al detener la aplicación.

Requiere Java 21 y acceso a Maven Central la primera vez. Iniciar con:

```sh
./mvnw spring-boot:run
```

Swagger: http://localhost:8080/swagger-ui.html. Contrato: [openapi.yaml](openapi.yaml). Las pruebas automatizadas están pendientes; cuando se agreguen se ejecutarán con `./mvnw test`.

Ejemplos (los identificadores dependen de los datos creados):

```sh
curl -X POST http://localhost:8080/api/students -H 'Content-Type: application/json' -d '{"carne":"2026001","nombre":"Ana","correo":"ana@example.com"}'
curl -X POST http://localhost:8080/api/courses -H 'Content-Type: application/json' -d '{"codigo":"MAT1","nombre":"Matemática","cupo":30}'
curl http://localhost:8080/api/courses
curl -X POST http://localhost:8080/api/students/1/courses -H 'Content-Type: application/json' -d '{"courseId":1}'
curl http://localhost:8080/api/students/1/courses
```

| Estado | Código | Significado |
| --- | --- | --- |
| 400 | VALIDATION_ERROR | Entrada inválida |
| 404 | RESOURCE_NOT_FOUND | Recurso o ruta inexistente |
| 405 | METHOD_NOT_ALLOWED | Método no permitido |
| 409 | DUPLICATE_RESOURCE | Carné, correo o código repetido |
| 409 | COURSE_ALREADY_ASSIGNED | Curso ya asignado |
| 409 | COURSE_FULL | Curso sin cupo |
| 500 | INTERNAL_ERROR | Error interno |

```text
presentación → puerto de entrada (UseCase) ← servicio de aplicación → dominio ← infraestructura (JPA)
```
