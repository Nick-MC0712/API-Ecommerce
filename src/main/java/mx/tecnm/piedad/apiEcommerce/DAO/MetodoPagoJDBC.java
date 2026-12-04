package mx.tecnm.piedad.apiEcommerce.DAO;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import mx.tecnm.piedad.apiEcommerce.DTO.MetodoPago;
import mx.tecnm.piedad.apiEcommerce.util.Db;

@Repository
public class MetodoPagoJDBC {

    private static final String COLUMNAS = "id, nombre, comision";

    private final JdbcTemplate conexionDB;

    public MetodoPagoJDBC(JdbcTemplate conexionDB) {
        this.conexionDB = conexionDB;
    }

    public List<MetodoPago> getMetodosPago() {
        String sql = "SELECT " + COLUMNAS + " FROM metodos_pago WHERE activo = TRUE";
        return conexionDB.query(sql, new MetodoPagoRowMapper());
    }

    public Optional<MetodoPago> getMetodoPagoById(String id) {
        String sql = "SELECT " + COLUMNAS + " FROM metodos_pago WHERE id = ? And activo = TRUE";
        return conexionDB.query(sql, new MetodoPagoRowMapper(), Db.uuid(id))
                .stream().findFirst();
    }

    public MetodoPago createMetodoPago(MetodoPago m) {
        UUID id = UUID.randomUUID();
        String sql = "INSERT INTO metodos_pago (" + COLUMNAS + ") VALUES (?, ?, ?)";
        conexionDB.update(sql, id, m.getNombre(), m.getComision());
        return new MetodoPago(id.toString(), m.getNombre(), m.getComision());
    }

    public MetodoPago updateMetodoPago(String id, MetodoPago m) {
        String sql = "UPDATE metodos_pago SET nombre = ?, comision = ? WHERE id = ? AND activo = TRUE";
        conexionDB.update(sql, m.getNombre(), m.getComision(), Db.uuid(id));
        return new MetodoPago(id, m.getNombre(), m.getComision());
    }

    public void deleteMetodoPago(String id) {
        String sql = "UPDATE metodos_pago SET activo = false WHERE id = ? AND activo = TRUE";
        conexionDB.update(sql, Db.uuid(id));
    }
}

