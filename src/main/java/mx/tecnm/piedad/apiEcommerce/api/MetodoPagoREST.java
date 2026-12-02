package mx.tecnm.piedad.apiEcommerce.api;

import java.net.URI;
import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import mx.tecnm.piedad.apiEcommerce.DAO.MetodoPagoJDBC;
import mx.tecnm.piedad.apiEcommerce.DTO.MetodoPago;

@RestController
@RequestMapping("/api/metodos-pago")
public class MetodoPagoREST {

    private final MetodoPagoJDBC repositorio;

    public MetodoPagoREST(MetodoPagoJDBC repositorio) {
        this.repositorio = repositorio;
    }

    @GetMapping
    public List<MetodoPago> getMetodosPago() {
        return repositorio.getMetodosPago();
    }

    @GetMapping("/{id}")
    public ResponseEntity<MetodoPago> getMetodoPagoById(@PathVariable String id) {
        return repositorio.getMetodoPagoById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<MetodoPago> createMetodoPago(@RequestBody MetodoPago metodo) {
        MetodoPago creado = repositorio.createMetodoPago(metodo);
        return ResponseEntity.created(URI.create("/api/metodos-pago/" + creado.getId())).body(creado);
    }

    @PutMapping("/{id}")
    public ResponseEntity<MetodoPago> updateMetodoPago(@PathVariable String id, @RequestBody MetodoPago metodo) {
        try {
            if (repositorio.getMetodoPagoById(id).isEmpty()) {
                return ResponseEntity.notFound().build();
            }
            return ResponseEntity.ok(repositorio.updateMetodoPago(id, metodo));
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().build();
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteMetodoPago(@PathVariable String id) {
        try {
            if (repositorio.getMetodoPagoById(id).isEmpty()) {
                return ResponseEntity.notFound().build();
            }
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().build();
        }
        repositorio.deleteMetodoPago(id);
        return ResponseEntity.noContent().build();
    }
}

