package mx.tecnm.piedad.apiEcommerce.api;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataAccessException;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.dao.EmptyResultDataAccessException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import mx.tecnm.piedad.apiEcommerce.DAO.EnvioJDBC;
import mx.tecnm.piedad.apiEcommerce.DTO.Envio;

@RestController
@RequestMapping("/api/envios")
public class EnvioREST {
    @Autowired
    EnvioJDBC repositorio;

    // Obtener la coleccion de envios
    @GetMapping
    public List<Envio> getEnvios() {
        return repositorio.getEnvios();
    }

    // Obtener el documento de un envio en especifico
    @GetMapping("/{id}")
    public ResponseEntity<?> getEnvioById(@PathVariable String id) {
        try {
            return ResponseEntity.ok(repositorio.getEnvioById(id));
        } catch (EmptyResultDataAccessException ex) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Envío no encontrado");
        } catch (IllegalArgumentException ex) {
            return ResponseEntity.badRequest().body("ID inválido");
        }
    }

    // Crear un nuevo envio
    @PostMapping
    public ResponseEntity<?> createEnvio(@RequestBody Envio envio) {
        try {
            Envio creado = repositorio.createEnvio(envio);
            return ResponseEntity.status(HttpStatus.CREATED).body(creado);
        } catch (DataIntegrityViolationException | IllegalArgumentException | NullPointerException ex) {
            return ResponseEntity.badRequest().body("Error al crear envío: verifique estado, seguimiento y llaves foráneas");
        }
    }

    // Actualizar la informacion de un envio
    @PutMapping("/{id}")
    public ResponseEntity<?> updateEnvio(@PathVariable String id, @RequestBody Envio envio) {
        try {
            repositorio.getEnvioById(id);
        }
        catch (DataAccessException e) {
            return ResponseEntity.notFound().build();
        }
        catch (Exception e) {
            return ResponseEntity
                .status(HttpStatus.CONFLICT)
                .body("Conflicto interno al actualizar la informacion del envio");
        }

        Envio envioActualizado = repositorio.updateEnvio(id, envio);
        
        return ResponseEntity.ok().body(envioActualizado);
    }

    // Eliminacion de un envio
    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteEnvio(@PathVariable String id) {
        try {
            repositorio.deleteEnvio(id);
        }
        catch (Exception e) {
            // Aunque el usuario no existe no hago nada
            // a pesar de que de error.
            // Esto se hace por que DELETE es idempotente
            // y debe generar el mismo resultado a pesar
            // de ser ejecutado N veces.
        }

        return ResponseEntity.noContent().build();
    }
}
