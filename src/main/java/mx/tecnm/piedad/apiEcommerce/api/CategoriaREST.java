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
}
