package mx.tecnm.piedad.apiEcommerce.DAO;

import java.util.List;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import mx.tecnm.piedad.apiEcommerce.DTO.DetalleCarrito;

@Repository 
public class DetalleCarritoJDBC {
    @Autowired
    private JdbcTemplate conexionDB;
    private String sql;

    public List<DetalleCarrito> getDetallesCarrito() {
        sql = "SELECT * FROM detalles_carrito";
        return conexionDB.query(sql, new DetalleCarritoRowMapper());
    }

    public DetalleCarrito getDetalleCarritoById(String id) {
        sql = "SELECT * FROM detalles_carrito WHERE id = ?";
        return conexionDB.queryForObject(sql, new DetalleCarritoRowMapper(), UUID.fromString(id));
    }

    public DetalleCarrito createDetalleCarrito(DetalleCarrito detalle) {
        UUID id = UUID.randomUUID();
        UUID productosId = UUID.fromString(detalle.getProductosId());
        UUID usuariosId = UUID.fromString(detalle.getUsuariosId());

        sql = "INSERT INTO detalles_carrito (id, cantidad, precio, productos_id, usuarios_id) VALUES (?, ?, ?, ?, ?)";
        conexionDB.update(sql, id, detalle.getCantidad(), detalle.getPrecio(), productosId, usuariosId);

        return new DetalleCarrito(id.toString(), detalle.getCantidad(), detalle.getPrecio(),
                detalle.getProductosId(), detalle.getUsuariosId());
    }
}
