package mx.tecnm.piedad.apiEcommerce.DAO;

import java.sql.ResultSet;
import java.sql.SQLException;

import org.springframework.jdbc.core.RowMapper;

import mx.tecnm.piedad.apiEcommerce.DTO.DetallePedido;

public class DetallePedidoRowMapper implements RowMapper<DetallePedido>{
    @Override 
    public DetallePedido mapRow(ResultSet rs, int rowNum) throws SQLException {
        String id = rs.getString("id");
        int cantidad = rs.getInt("cantidad");
        double precio = rs.getDouble("precio");
        String productosId = rs.getString("productos_id");
        String pedidosId = rs.getString("pedidos_id");

        return new DetallePedido(id, cantidad, precio, productosId, pedidosId);
    }
}
