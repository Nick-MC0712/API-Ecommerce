package mx.tecnm.piedad.apiEcommerce.DAO;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

import mx.tecnm.piedad.apiEcommerce.DTO.Usuario;
import mx.tecnm.piedad.apiEcommerce.util.Db;

@Repository
public class UsuarioJDBC {

    private static final String COLUMNAS = "id, nombre, email, telefono, sexo, fecha_nacimiento, contrasena";

    private static final RowMapper<Usuario> MAPPER = (rs, n) -> new Usuario(
            rs.getString("id"),
            rs.getString("nombre"),
            rs.getString("email"),
            rs.getString("telefono"),
            rs.getString("sexo"),
            rs.getObject("fecha_nacimiento", LocalDate.class),
            rs.getString("contrasena"));

    private final JdbcTemplate conexionDB;

    public UsuarioJDBC(JdbcTemplate conexionDB) {
        this.conexionDB = conexionDB;
    }

    public List<Usuario> getUsuarios() {
        return conexionDB.query("SELECT " + COLUMNAS + " FROM usuarios", MAPPER);
    }

    public Optional<Usuario> getUsuarioById(String id) {
        return conexionDB.query("SELECT " + COLUMNAS + " FROM usuarios WHERE id = ?", MAPPER, Db.uuid(id))
                .stream().findFirst();
    }

    public Usuario createUsuario(Usuario u) {
        UUID id = UUID.randomUUID();
        conexionDB.update("INSERT INTO usuarios (" + COLUMNAS + ") VALUES (?, ?, ?, ?, ?, ?, ?)",
                id, u.getNombre(), u.getEmail(), u.getTelefono(), Db.enumPg(u.getSexo()),
                u.getFechaNacimiento(), u.getContrasena());
        return new Usuario(id.toString(), u.getNombre(), u.getEmail(), u.getTelefono(), u.getSexo(),
                u.getFechaNacimiento(), u.getContrasena());
    }
}
