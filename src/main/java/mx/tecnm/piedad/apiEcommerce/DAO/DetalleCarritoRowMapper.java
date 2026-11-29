package mx.tecnm.piedad.apiEcommerce.DAO;

import java.sql.ResultSet;
import java.sql.SQLException;

import org.springframework.jdbc.core.RowMapper;

import mx.tecnm.piedad.apiEcommerce.DTO.DetalleCarrito;

public class DetalleCarritoRowMapper implements RowMapper<DetalleCarrito>{
    @Override
    public DetalleCarrito mapRow(ResultSet rs, int rowNum) throws SQLException {
        String id = rs.getString("id");
        int cantidad = rs.getInt("cantidad");
        double precio = rs.getDouble("precio");
        String productosId = rs.getString("productos_id");
        String usuariosId = rs.getString("usuarios_id");

        return new DetalleCarrito(id, cantidad, precio, productosId, usuariosId);
    }
}
