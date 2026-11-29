package mx.tecnm.piedad.apiEcommerce.api;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.dao.EmptyResultDataAccessException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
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

    @GetMapping
    public List<Envio> getEnvios() {
        return repositorio.getEnvios();
    }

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

    @PostMapping
    public ResponseEntity<?> createEnvio(@RequestBody Envio envio) {
        try {
            Envio creado = repositorio.createEnvio(envio);
            return ResponseEntity.status(HttpStatus.CREATED).body(creado);
        } catch (DataIntegrityViolationException | IllegalArgumentException | NullPointerException ex) {
            return ResponseEntity.badRequest().body("Error al crear envío: verifique estado, seguimiento y llaves foráneas");
        }
    }
}
