package mx.tecnm.piedad.apiEcommerce.DAO;

import java.math.BigDecimal;
import java.sql.ResultSet;
import java.sql.SQLException;

import org.springframework.jdbc.core.RowMapper;

import mx.tecnm.piedad.apiEcommerce.DTO.MetodoPago;

public class MetodoPagoRowMapper implements RowMapper<MetodoPago> {

    @Override
    public MetodoPago mapRow(ResultSet rs, int rowNum) throws SQLException {
        String id = rs.getString("id");
        String nombre = rs.getString("nombre");
        BigDecimal comision = rs.getBigDecimal("comision");

        return new MetodoPago(id, nombre, comision);
    }
}