package mx.tecnm.piedad.apiEcommerce.DAO;

import java.util.List;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import mx.tecnm.piedad.apiEcommerce.DTO.Pedido;

@Repository 
public class PedidoJDBC {
    @Autowired
    private JdbcTemplate conexionDB;
    private String sql;

    public List<Pedido> getPedidos() {
        sql = "SELECT * FROM pedidos WHERE activo = TRUE";
        return conexionDB.query(sql, new PedidoRowMapper());
    }

    public Pedido getPedidoById(String id) {
        sql = "SELECT * FROM pedidos WHERE id = ? AND activo = TRUE";
        return conexionDB.queryForObject(sql, new PedidoRowMapper(), UUID.fromString(id));
    }

    public Pedido createPedido(Pedido pedido) {
        UUID id = UUID.randomUUID();
        UUID numero = (pedido.getNumero() == null || pedido.getNumero().isBlank())
                ? UUID.randomUUID()
                : UUID.fromString(pedido.getNumero());
        UUID usuariosId = UUID.fromString(pedido.getUsuariosId());
        UUID metodosPagoId = UUID.fromString(pedido.getMetodosPagoId());

        sql = "INSERT INTO pedidos (id, numero, importe_productos, importe_envio, usuarios_id, metodos_pago_id) VALUES (?, ?, ?, ?, ?, ?)";
        conexionDB.update(sql, id, numero, pedido.getImporteProductos(),
                pedido.getImporteEnvio(), usuariosId, metodosPagoId);

        sql = "SELECT * FROM pedidos WHERE id = ?";
        return conexionDB.queryForObject(sql, new PedidoRowMapper(), id);
    }

    public Pedido updatePedido(String id, Pedido pedido) {
        sql = """
            UPDATE pedidos SET
                fecha = ?::timestamptz, numero = ?, importe_productos = ?, usuarios_id = ?, metodos_pago_id = ?, fecha_hora_pago = ?::timestamptz
            WHERE
                id = ?
            RETURNING *
        """;

        return conexionDB.queryForObject( sql, new PedidoRowMapper(),
            pedido.getFecha(),
            UUID.fromString(pedido.getNumero()),
            pedido.getImporteProductos(),
            UUID.fromString(pedido.getUsuariosId()),
            UUID.fromString(pedido.getMetodosPagoId()),
            pedido.getFechaHoraPago(),
            UUID.fromString(id)
        );
    }

    public void deletePedido(String id) {
        sql = """
            UPDATE pedidos SET
                activo = FALSE
            WHERE id = ?
        """;

        conexionDB.update(sql, UUID.fromString(id));
    }
}
