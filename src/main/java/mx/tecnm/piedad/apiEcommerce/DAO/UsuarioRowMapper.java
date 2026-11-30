package mx.tecnm.piedad.apiEcommerce.DAO;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDate;

import org.springframework.jdbc.core.RowMapper;

import mx.tecnm.piedad.apiEcommerce.DTO.Usuario;

public class UsuarioRowMapper implements RowMapper<Usuario> {

    @Override
    public Usuario mapRow(ResultSet rs, int rowNum) throws SQLException {
        String id = rs.getString("id");
        String nombre = rs.getString("nombre");
        String email = rs.getString("email");
        String telefono = rs.getString("telefono");
        String sexo = rs.getString("sexo");
        LocalDate fechaNacimiento = rs.getObject("fecha_nacimiento", LocalDate.class);
        String contrasena = rs.getString("contrasena");

        return new Usuario(id, nombre, email, telefono, sexo, fechaNacimiento, contrasena);
    }
}