package mx.tecnm.piedad.apiEcommerce.DAO;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import mx.tecnm.piedad.apiEcommerce.DTO.Usuario;
import mx.tecnm.piedad.apiEcommerce.util.Db;

@Repository
public class UsuarioJDBC {

    private static final String COLUMNAS = "id, nombre, email, telefono, sexo, fecha_nacimiento, contrasena";

    private final JdbcTemplate conexionDB;

    public UsuarioJDBC(JdbcTemplate conexionDB) {
        this.conexionDB = conexionDB;
    }

    public List<Usuario> getUsuarios() {
        String sql = "SELECT " + COLUMNAS + " FROM usuarios WHERE activo = TRUE";
        return conexionDB.query(sql, new UsuarioRowMapper());
    }

    public Optional<Usuario> getUsuarioById(String id) {
        String sql = "SELECT " + COLUMNAS + " FROM usuarios WHERE id = ? AND activo = TRUE";
        return conexionDB.query(sql, new UsuarioRowMapper(), Db.uuid(id))
                .stream().findFirst();
    }

    public Usuario createUsuario(Usuario u) {
        UUID id = UUID.randomUUID();
        String sql = "INSERT INTO usuarios (" + COLUMNAS + ") VALUES (?, ?, ?, ?, ?, ?, ?)";

        conexionDB.update( sql, 
            id, 
            u.getNombre(), 
            u.getEmail(), 
            u.getTelefono(),
            Db.enumPg(u.getSexo()), 
            u.getFechaNacimiento(), 
            u.getContrasena()
        );

        return new Usuario(id.toString(), u.getNombre(), u.getEmail(), u.getTelefono(), u.getSexo(),
                u.getFechaNacimiento(), u.getContrasena());
    }
 
    public Usuario updateUsuario(String id, Usuario usuario) {
        String sql = """
            UPDATE usuarios SET
                nombre = ?, email = ?, telefono = ?, sexo = ?, fecha_nacimiento = ?
            WHERE
                id = ?
            RETURNING *
        """;

        return conexionDB.queryForObject( sql, new UsuarioRowMapper(),
            usuario.getNombre(),
            usuario.getEmail(),
            usuario.getTelefono(),
            Db.enumPg(usuario.getSexo()),
            usuario.getFechaNacimiento(),
            UUID.fromString(id)
        );
    }

    public void deleteUsuario(String id) {
        String sql = """
            UPDATE usuarios SET
                activo = FALSE
            WHERE id = ?
        """;

        conexionDB.update(sql,
            UUID.fromString(id)
        );
    }
}