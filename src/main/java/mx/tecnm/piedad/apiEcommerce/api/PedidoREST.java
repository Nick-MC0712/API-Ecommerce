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

import mx.tecnm.piedad.apiEcommerce.DAO.PedidoJDBC;
import mx.tecnm.piedad.apiEcommerce.DTO.Pedido;

@RestController 
@RequestMapping("/api/pedidos")
public class PedidoREST {
    @Autowired
    PedidoJDBC repositorio;

    // Obtener la coleccion de pedidos
    @GetMapping
    public List<Pedido> getPedidos() {
        return repositorio.getPedidos();
    }

    // Obtener el documento de un pedido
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

    // Crear un pedido
    @PostMapping
    public ResponseEntity<?> createPedido(@RequestBody Pedido pedido) {
        try {
            Pedido creado = repositorio.createPedido(pedido);
            return ResponseEntity.status(HttpStatus.CREATED).body(creado);
        } catch (DataIntegrityViolationException | IllegalArgumentException | NullPointerException ex) {
            return ResponseEntity.badRequest().body("Error al crear pedido: verifique los datos y llaves foráneas");
        }
    }

    // Actualizar la informacion de un pedido
    @PutMapping("/{id}")
    public ResponseEntity<?> updatePedido(@PathVariable String id, @RequestBody Pedido pedido) {
        try {
            repositorio.getPedidoById(id);
        }
        catch (DataAccessException e) {
            return ResponseEntity.notFound().build();
        }
        catch (Exception e) {
            System.err.println(e.getMessage());
            return ResponseEntity
                .status(HttpStatus.CONFLICT)
                .body("Conflicto interno al actualizar el pedido");
        }

        Pedido pedidoActualizado = repositorio.updatePedido(id, pedido);

        return ResponseEntity.ok().body(pedidoActualizado);
    }

    // Eliminar un pedido
    @DeleteMapping ("/{id}")
    public ResponseEntity<?> deletePedido(@PathVariable String id) {
        try {
            repositorio.deletePedido(id);    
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
