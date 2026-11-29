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

import mx.tecnm.piedad.apiEcommerce.DAO.DetallePedidoJDBC;
import mx.tecnm.piedad.apiEcommerce.DTO.DetallePedido;

@RestController
@RequestMapping("/api/detalles-pedido")
public class DetallePedidoREST {
    @Autowired
    DetallePedidoJDBC repositorio;

    @GetMapping
    public List<DetallePedido> getDetallesPedido() {
        return repositorio.getDetallesPedido();
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> getDetallePedidoById(@PathVariable String id) {
        try {
            return ResponseEntity.ok(repositorio.getDetallePedidoById(id));
        } catch (EmptyResultDataAccessException ex) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Detalle de pedido no encontrado");
        } catch (IllegalArgumentException ex) {
            return ResponseEntity.badRequest().body("ID inválido");
        }
    }

    @PostMapping
    public ResponseEntity<?> createDetallePedido(@RequestBody DetallePedido detalle) {
        try {
            DetallePedido creado = repositorio.createDetallePedido(detalle);
            return ResponseEntity.status(HttpStatus.CREATED).body(creado);
        } catch (DataIntegrityViolationException | IllegalArgumentException | NullPointerException ex) {
            return ResponseEntity.badRequest().body("Error al crear detalle de pedido: verifique cantidad, precio y llaves foráneas");
        }
    }
}
