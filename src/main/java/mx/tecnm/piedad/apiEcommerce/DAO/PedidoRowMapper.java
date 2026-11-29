package mx.tecnm.piedad.apiEcommerce.DAO;

import java.sql.ResultSet;
import java.sql.SQLException;
import org.springframework.jdbc.core.RowMapper;
import mx.tecnm.piedad.apiEcommerce.DTO.Pedido;

public class PedidoRowMapper implements RowMapper<Pedido> {
    @Override 
    public Pedido mapRow(ResultSet rs, int rowNum) throws SQLException {
        String id = rs.getString("id");
        String fecha = rs.getString("fecha");
        String numero = rs.getString("numero");
        double importeProductos = rs.getDouble("importe_productos");
        double importeEnvio = rs.getDouble("importe_envio");
        String usuariosId = rs.getString("usuarios_id");
        String metodosPagoId = rs.getString("metodos_pago_id");
        String fechaHoraPago = rs.getString("fecha_hora_pago");
        double importeIva = rs.getDouble("importe_iva");
        double total = rs.getDouble("total");

        return new Pedido(id, fecha, numero, importeProductos, importeEnvio, usuariosId, metodosPagoId, fechaHoraPago, importeIva, total);
    }
}
