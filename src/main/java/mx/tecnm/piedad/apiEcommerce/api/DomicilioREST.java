package mx.tecnm.piedad.apiEcommerce.api;

import java.net.URI;
import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import mx.tecnm.piedad.apiEcommerce.DAO.DomicilioJDBC;
import mx.tecnm.piedad.apiEcommerce.DTO.Domicilio;

@RestController
@RequestMapping("/api/domicilios")
public class DomicilioREST {

    private final DomicilioJDBC repositorio;

    public DomicilioREST(DomicilioJDBC repositorio) {
        this.repositorio = repositorio;
    }

    @GetMapping
    public List<Domicilio> getDomicilios() {
        return repositorio.getDomicilios();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Domicilio> getDomicilioById(@PathVariable String id) {
        return repositorio.getDomicilioById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<Domicilio> createDomicilio(@RequestBody Domicilio domicilio) {
        Domicilio creado = repositorio.createDomicilio(domicilio);
        return ResponseEntity.created(URI.create("/api/domicilios/" + creado.getId())).body(creado);
    }
}
