package mx.tecnm.piedad.apiEcommerce.DAO;

import java.sql.ResultSet;
import java.sql.SQLException;

import org.springframework.jdbc.core.RowMapper;

import mx.tecnm.piedad.apiEcommerce.DTO.Envio;

public class EnvioRowMapper implements RowMapper<Envio>{
    @Override
    public Envio mapRow(ResultSet rs, int rowNum) throws SQLException {
        String id = rs.getString("id");
        String fechaEntrega = rs.getString("fecha_entrega");
        String fecha = rs.getString("fecha");
        String estado = rs.getString("estado");
        String numeroSeguimiento = rs.getString("numero_seguimiento");
        String domiciliosId = rs.getString("domicilios_id");
        String pedidosId = rs.getString("pedidos_id");

        return new Envio(id, fechaEntrega, fecha, estado, numeroSeguimiento, domiciliosId, pedidosId);
    }
}
