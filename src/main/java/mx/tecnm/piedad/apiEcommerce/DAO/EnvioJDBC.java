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
        sql = "SELECT * FROM envios";
        return conexionDB.query(sql, new EnvioRowMapper());
    }

    public Envio getEnvioById(String id) {
        sql = "SELECT * FROM envios WHERE id = ?";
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
}
