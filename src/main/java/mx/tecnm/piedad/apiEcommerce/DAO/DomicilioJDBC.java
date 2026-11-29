package mx.tecnm.piedad.apiEcommerce.DAO;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

import mx.tecnm.piedad.apiEcommerce.DTO.Domicilio;
import mx.tecnm.piedad.apiEcommerce.util.Db;

@Repository
public class DomicilioJDBC {

    private static final String COLUMNAS = "id, calle, numero, colonia, cp, estado, ciudad, usuarios_id";

    private static final RowMapper<Domicilio> MAPPER = (rs, n) -> new Domicilio(
            rs.getString("id"),
            rs.getString("calle"),
            rs.getString("numero"),
            rs.getString("colonia"),
            rs.getString("cp"),
            rs.getString("estado"),
            rs.getString("ciudad"),
            rs.getString("usuarios_id"));

    private final JdbcTemplate conexionDB;

    public DomicilioJDBC(JdbcTemplate conexionDB) {
        this.conexionDB = conexionDB;
    }

    public List<Domicilio> getDomicilios() {
        return conexionDB.query("SELECT " + COLUMNAS + " FROM domicilios", MAPPER);
    }

    public Optional<Domicilio> getDomicilioById(String id) {
        return conexionDB.query("SELECT " + COLUMNAS + " FROM domicilios WHERE id = ?", MAPPER, Db.uuid(id))
                .stream().findFirst();
    }

    public Domicilio createDomicilio(Domicilio d) {
        UUID id = UUID.randomUUID();
        conexionDB.update("INSERT INTO domicilios (" + COLUMNAS + ") VALUES (?, ?, ?, ?, ?, ?, ?, ?)",
                id, d.getCalle(), d.getNumero(), d.getColonia(), d.getCp(), d.getEstado(), d.getCiudad(),
                Db.uuidONulo(d.getUsuariosId()));
        return new Domicilio(id.toString(), d.getCalle(), d.getNumero(), d.getColonia(), d.getCp(), d.getEstado(),
                d.getCiudad(), d.getUsuariosId());
    }
}
