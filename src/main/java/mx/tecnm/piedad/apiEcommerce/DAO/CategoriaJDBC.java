package mx.tecnm.piedad.apiEcommerce.DAO;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

import mx.tecnm.piedad.apiEcommerce.DTO.Categoria;
import mx.tecnm.piedad.apiEcommerce.util.Db;

@Repository
public class CategoriaJDBC {

    private static final String COLUMNAS = "id, nombre";

    private static final RowMapper<Categoria> MAPPER = (rs, n) -> new Categoria(
            rs.getString("id"),
            rs.getString("nombre"));

    private final JdbcTemplate conexionDB;

    public CategoriaJDBC(JdbcTemplate conexionDB) {
        this.conexionDB = conexionDB;
    }

    public List<Categoria> getCategorias() {
        return conexionDB.query("SELECT " + COLUMNAS + " FROM categorias", MAPPER);
    }

    public Optional<Categoria> getCategoriaById(String id) {
        return conexionDB.query("SELECT " + COLUMNAS + " FROM categorias WHERE id = ?", MAPPER, Db.uuid(id))
                .stream().findFirst();
    }

    public Categoria createCategoria(Categoria c) {
        UUID id = UUID.randomUUID();
        conexionDB.update("INSERT INTO categorias (" + COLUMNAS + ") VALUES (?, ?)", id, c.getNombre());
        return new Categoria(id.toString(), c.getNombre());
    }
}
