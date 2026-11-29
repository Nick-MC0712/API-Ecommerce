package mx.tecnm.piedad.apiEcommerce.DAO;

import java.util.List;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import mx.tecnm.piedad.apiEcommerce.DTO.DetallePedido;

@Repository 
public class DetallePedidoJDBC {
    @Autowired
    private JdbcTemplate conexionDB;
    private String sql;

    public List<DetallePedido> getDetallesPedido() {
        sql = "SELECT * FROM detalles_pedido";
        return conexionDB.query(sql, new DetallePedidoRowMapper());
    }

    public DetallePedido getDetallePedidoById(String id) {
        sql = "SELECT * FROM detalles_pedido WHERE id = ?";
        return conexionDB.queryForObject(sql, new DetallePedidoRowMapper(), UUID.fromString(id));
    }

    public DetallePedido createDetallePedido(DetallePedido detalle) {
        UUID id = UUID.randomUUID();
        UUID productosId = UUID.fromString(detalle.getProductosId());
        UUID pedidosId = UUID.fromString(detalle.getPedidosId());

        sql = "INSERT INTO detalles_pedido (id, cantidad, precio, productos_id, pedidos_id) VALUES (?, ?, ?, ?, ?)";
        conexionDB.update(sql, id, detalle.getCantidad(), detalle.getPrecio(), productosId, pedidosId);

        return new DetallePedido(id.toString(), detalle.getCantidad(), detalle.getPrecio(),
                detalle.getProductosId(), detalle.getPedidosId());
    }
}
