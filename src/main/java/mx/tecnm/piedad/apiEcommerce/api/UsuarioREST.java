package mx.tecnm.piedad.apiEcommerce.api;

import java.net.URI;
import java.util.List;

import org.springframework.dao.DataAccessException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.DeleteMapping;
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

    @PutMapping("/{id}")
    public ResponseEntity<?> updateUsuario(@PathVariable String id, @RequestBody Usuario usuario) {
        try {
            repositorio.getUsuarioById(id);
        }
        catch (DataAccessException e) {
            return ResponseEntity.notFound().build();
        }
        catch (Exception e) {
            System.err.println(e.getMessage());
            return ResponseEntity
                .status(HttpStatus.CONFLICT)
                .body("Conflicto interno al actualizar el cliente");
        }

        Usuario usuarioActualizado = repositorio.updateUsuario(id, usuario);
        return ResponseEntity.ok().body(usuarioActualizado);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteUsuario(@PathVariable String id) {
        try {
            repositorio.deleteUsuario(id);    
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
