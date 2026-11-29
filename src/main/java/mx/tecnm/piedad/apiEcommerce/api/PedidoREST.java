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

import mx.tecnm.piedad.apiEcommerce.DAO.PedidoJDBC;
import mx.tecnm.piedad.apiEcommerce.DTO.Pedido;

@RestController 
@RequestMapping("/api/pedidos")
public class PedidoREST {
    @Autowired
    PedidoJDBC repositorio;

    @GetMapping
    public List<Pedido> getPedidos() {
        return repositorio.getPedidos();
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> getPedidoById(@PathVariable String id) {
        try {
            return ResponseEntity.ok(repositorio.getPedidoById(id));
        } catch (EmptyResultDataAccessException ex) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Pedido no encontrado");
        } catch (IllegalArgumentException ex) {
            return ResponseEntity.badRequest().body("ID de pedido inválido");
        }
    }

    @PostMapping
    public ResponseEntity<?> createPedido(@RequestBody Pedido pedido) {
        try {
            Pedido creado = repositorio.createPedido(pedido);
            return ResponseEntity.status(HttpStatus.CREATED).body(creado);
        } catch (DataIntegrityViolationException | IllegalArgumentException | NullPointerException ex) {
            return ResponseEntity.badRequest().body("Error al crear pedido: verifique los datos y llaves foráneas");
        }
    }
}
