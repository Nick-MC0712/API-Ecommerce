package mx.tecnm.piedad.apiEcommerce.DAO;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import mx.tecnm.piedad.apiEcommerce.DTO.Domicilio;
import mx.tecnm.piedad.apiEcommerce.util.Db;

@Repository
public class DomicilioJDBC {

    private static final String COLUMNAS = "id, calle, numero, colonia, cp, estado, ciudad, usuarios_id";

    private final JdbcTemplate conexionDB;

    public DomicilioJDBC(JdbcTemplate conexionDB) {
        this.conexionDB = conexionDB;
    }

    public List<Domicilio> getDomicilios() {
        String sql = "SELECT " + COLUMNAS + " FROM domicilios";
        return conexionDB.query(sql, new DomicilioRowMapper());
    }

    public Optional<Domicilio> getDomicilioById(String id) {
        String sql = "SELECT " + COLUMNAS + " FROM domicilios WHERE id = ?";
        return conexionDB.query(sql, new DomicilioRowMapper(), Db.uuid(id))
                .stream().findFirst();
    }

    public Domicilio createDomicilio(Domicilio d) {
        UUID id = UUID.randomUUID();
        String sql = "INSERT INTO domicilios (" + COLUMNAS + ") VALUES (?, ?, ?, ?, ?, ?, ?, ?)";
        conexionDB.update(sql, id, d.getCalle(), d.getNumero(), d.getColonia(), d.getCp(),
                d.getEstado(), d.getCiudad(), Db.uuidONulo(d.getUsuariosId()));
        return new Domicilio(id.toString(), d.getCalle(), d.getNumero(), d.getColonia(), d.getCp(),
                d.getEstado(), d.getCiudad(), d.getUsuariosId());
    }
}
