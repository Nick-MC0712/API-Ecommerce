package mx.tecnm.piedad.apiEcommerce.api;

import java.util.Map;

import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.dao.EmptyResultDataAccessException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

/** Traduce errores de formato e integridad referencial a respuestas 400 Bad Request. */
@RestControllerAdvice
public class ManejadorErrores {

    @ExceptionHandler(IllegalArgumentException.class)
    public ResponseEntity<Map<String, String>> formatoInvalido(IllegalArgumentException e) {
        return ResponseEntity.badRequest()
                .body(Map.of("error", "Dato con formato inválido (UUID, fecha o valor no permitido)",
                        "detalle", String.valueOf(e.getMessage())));
    }

    /** Red de seguridad: cualquier consulta que espere una fila y no la encuentre responde 404, no 500. */
    @ExceptionHandler(EmptyResultDataAccessException.class)
    public ResponseEntity<Map<String, String>> noEncontrado(EmptyResultDataAccessException e) {
        return ResponseEntity.status(HttpStatus.NOT_FOUND)
                .body(Map.of("error", "Recurso no encontrado"));
    }

    @ExceptionHandler(DataIntegrityViolationException.class)
    public ResponseEntity<Map<String, String>> integridad(DataIntegrityViolationException e) {
        return ResponseEntity.badRequest()
                .body(Map.of("error", "Violación de integridad: llave foránea inexistente, dato nulo o duplicado",
                        "detalle", String.valueOf(e.getMostSpecificCause().getMessage())));
    }
}