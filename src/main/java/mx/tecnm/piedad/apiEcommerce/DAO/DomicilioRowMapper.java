package mx.tecnm.piedad.apiEcommerce.DAO;

import java.sql.ResultSet;
import java.sql.SQLException;

import org.springframework.jdbc.core.RowMapper;

import mx.tecnm.piedad.apiEcommerce.DTO.Domicilio;

public class DomicilioRowMapper implements RowMapper<Domicilio> {

    @Override
    public Domicilio mapRow(ResultSet rs, int rowNum) throws SQLException {
        String id = rs.getString("id");
        String calle = rs.getString("calle");
        String numero = rs.getString("numero");
        String colonia = rs.getString("colonia");
        String cp = rs.getString("cp");
        String estado = rs.getString("estado");
        String ciudad = rs.getString("ciudad");
        String usuariosId = rs.getString("usuarios_id");

        return new Domicilio(id, calle, numero, colonia, cp, estado, ciudad, usuariosId);
    }
}