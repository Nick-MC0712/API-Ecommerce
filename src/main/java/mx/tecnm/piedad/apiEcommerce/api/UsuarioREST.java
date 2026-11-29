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

import mx.tecnm.piedad.apiEcommerce.DAO.UsuarioJDBC;
import mx.tecnm.piedad.apiEcommerce.DTO.Usuario;

@RestController
@RequestMapping("/api/usuarios")
public class UsuarioREST {

    private final UsuarioJDBC repositorio;

    public UsuarioREST(UsuarioJDBC repositorio) {
        this.repositorio = repositorio;
    }

    @GetMapping
    public List<Usuario> getUsuarios() {
        return repositorio.getUsuarios();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Usuario> getUsuarioById(@PathVariable String id) {
        return repositorio.getUsuarioById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<Usuario> createUsuario(@RequestBody Usuario usuario) {
        Usuario creado = repositorio.createUsuario(usuario);
        return ResponseEntity.created(URI.create("/api/usuarios/" + creado.getId())).body(creado);
    }
}
