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

import mx.tecnm.piedad.apiEcommerce.DAO.DetalleCarritoJDBC;
import mx.tecnm.piedad.apiEcommerce.DTO.DetalleCarrito;

@RestController 
@RequestMapping("/api/detalles-carrito")
public class DetalleCarritoREST {
    @Autowired
    DetalleCarritoJDBC repositorio;

    @GetMapping
    public List<DetalleCarrito> getDetallesCarrito() {
        return repositorio.getDetallesCarrito();
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> getDetalleCarritoById(@PathVariable String id) {
        try {
            return ResponseEntity.ok(repositorio.getDetalleCarritoById(id));
        } catch (EmptyResultDataAccessException ex) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Ítem de carrito no encontrado");
        } catch (IllegalArgumentException ex) {
            return ResponseEntity.badRequest().body("ID inválido");
        }
    }

    @PostMapping
    public ResponseEntity<?> createDetalleCarrito(@RequestBody DetalleCarrito detalle) {
        try {
            DetalleCarrito creado = repositorio.createDetalleCarrito(detalle);
            return ResponseEntity.status(HttpStatus.CREATED).body(creado);
        } catch (DataIntegrityViolationException | IllegalArgumentException | NullPointerException ex) {
            return ResponseEntity.badRequest().body("Error al agregar al carrito: verifique cantidad, precio y llaves foráneas");
        }
    }
}
