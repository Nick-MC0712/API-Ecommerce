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

import mx.tecnm.piedad.apiEcommerce.DAO.CategoriaJDBC;
import mx.tecnm.piedad.apiEcommerce.DTO.Categoria;

@RestController
@RequestMapping("/api/categorias")
public class CategoriaREST {

    private final CategoriaJDBC repositorio;

    public CategoriaREST(CategoriaJDBC repositorio) {
        this.repositorio = repositorio;
    }

    @GetMapping
    public List<Categoria> getCategorias() {
        return repositorio.getCategorias();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Categoria> getCategoriaById(@PathVariable String id) {
        return repositorio.getCategoriaById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<Categoria> createCategoria(@RequestBody Categoria categoria) {
        Categoria creada = repositorio.createCategoria(categoria);
        return ResponseEntity.created(URI.create("/api/categorias/" + creada.getId())).body(creada);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Categoria> updateCategoria(@PathVariable String id, @RequestBody Categoria categoria) {
        try {
            if (repositorio.getCategoriaById(id).isEmpty()) {
                return ResponseEntity.notFound().build();
            }
            return ResponseEntity.ok(repositorio.updateCategoria(id, categoria));
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().build();
        }
    }
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteCategoria(@PathVariable String id) {
        try {
            if (repositorio.getCategoriaById(id).isEmpty()) {
                return ResponseEntity.notFound().build();
            }
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().build();
        }
        repositorio.deleteCategoria(id);
        return ResponseEntity.noContent().build();
    }
}

