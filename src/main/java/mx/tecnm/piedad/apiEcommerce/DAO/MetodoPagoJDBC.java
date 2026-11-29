package mx.tecnm.piedad.apiEcommerce.DAO;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

import mx.tecnm.piedad.apiEcommerce.DTO.MetodoPago;
import mx.tecnm.piedad.apiEcommerce.util.Db;

@Repository
public class MetodoPagoJDBC {

    private static final String COLUMNAS = "id, nombre, comision";

    private static final RowMapper<MetodoPago> MAPPER = (rs, n) -> new MetodoPago(
            rs.getString("id"),
            rs.getString("nombre"),
            rs.getBigDecimal("comision"));

    private final JdbcTemplate conexionDB;

    public MetodoPagoJDBC(JdbcTemplate conexionDB) {
        this.conexionDB = conexionDB;
    }

    public List<MetodoPago> getMetodosPago() {
        return conexionDB.query("SELECT " + COLUMNAS + " FROM metodos_pago", MAPPER);
    }

    public Optional<MetodoPago> getMetodoPagoById(String id) {
        return conexionDB.query("SELECT " + COLUMNAS + " FROM metodos_pago WHERE id = ?", MAPPER, Db.uuid(id))
                .stream().findFirst();
    }

    public MetodoPago createMetodoPago(MetodoPago m) {
        UUID id = UUID.randomUUID();
        conexionDB.update("INSERT INTO metodos_pago (" + COLUMNAS + ") VALUES (?, ?, ?)",
                id, m.getNombre(), m.getComision());
        return new MetodoPago(id.toString(), m.getNombre(), m.getComision());
    }
}
