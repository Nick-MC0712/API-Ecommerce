package mx.tecnm.piedad.apiEcommerce.DAO;

import java.util.List;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import mx.tecnm.piedad.apiEcommerce.DTO.Envio;

@Repository 
public class EnvioJDBC {
    @Autowired
    private JdbcTemplate conexionDB;
    private String sql;

    public List<Envio> getEnvios() {
        sql = "SELECT * FROM envios WHERE activo = TRUE";
        return conexionDB.query(sql, new EnvioRowMapper());
    }

    public Envio getEnvioById(String id) {
        sql = "SELECT * FROM envios WHERE id = ? AND activo = TRUE";
        return conexionDB.queryForObject(sql, new EnvioRowMapper(), UUID.fromString(id));
    }

    public Envio createEnvio(Envio envio) {
        UUID id = UUID.randomUUID();
        UUID domiciliosId = UUID.fromString(envio.getDomiciliosId());
        UUID pedidosId = UUID.fromString(envio.getPedidosId());

        String estado = (envio.getEstado() == null || envio.getEstado().isBlank())
                ? "PENDIENTE"
                : envio.getEstado();

        sql = "INSERT INTO envios (id, estado, numero_seguimiento, domicilios_id, pedidos_id) VALUES (?, ?::estados_envios, ?, ?, ?)";
        conexionDB.update(sql, id, estado, envio.getNumeroSeguimiento(), domiciliosId, pedidosId);

        sql = "SELECT * FROM envios WHERE id = ?";
        return conexionDB.queryForObject(sql, new EnvioRowMapper(), id);
    }

    public Envio updateEnvio(String id, Envio envio) {
        sql = """
            UPDATE envios SET
                fecha_entrega = ?::timestamptz, fecha = ?::timestamptz, estado = ?::estados_envios, numero_seguimiento = ?, domicilios_id = ?, pedidos_id = ?
            WHERE 
                id = ?
            RETURNING *
        """;

        return conexionDB.queryForObject(sql, new EnvioRowMapper(),
            envio.getFechaEntrega(),
            envio.getFecha(),
            envio.getEstado(),
            envio.getNumeroSeguimiento(),
            UUID.fromString(envio.getDomiciliosId()),
            UUID.fromString(envio.getPedidosId()),
            UUID.fromString(id)
        );
    }

    public void deleteEnvio(String id) {
        String sql = """
            UPDATE envios SET
                activo = FALSE
            WHERE id = ?
        """;

        conexionDB.update(sql,
            UUID.fromString(id)
        );
    }
}
